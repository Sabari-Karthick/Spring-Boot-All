


import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.lang.reflect.Field;
import java.util.*;

@ControllerAdvice
public class VersionResponseAdvice implements ResponseBodyAdvice<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(VersionResponseAdvice.class);


    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        LOGGER.info("Entering Version Response Advice Supports ....");
//        boolean annotationPresent = returnType.getParameterType().isAnnotationPresent(ResponseVersion.class);
        HttpServletRequest request =
                ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes()))
                        .getRequest();
        String requestURI = request.getRequestURI();

//        LOGGER.info("IS Response Version Supported :: {}, containsVersion :: {}", annotationPresent, containsVersion);

//        annotationPresent = annotationPresent && containsVersion;
        boolean matches = requestURI.matches(".*/v\\d+/.*");
        LOGGER.info("Version Present");
        return matches;
    }


    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        LOGGER.info("Entering Version Response Advice Before Body Write ....");
        try {
            if (body == null) {
                return null;
            }

            if (body instanceof Collection<?> collection) {
                for (Object element : collection) {
                    applyVersioning(element, returnType, request);
                }
            } else {
                applyVersioning(body, returnType, request);
            }

            return body;
        } catch (NoSuchFieldException | IllegalAccessException e) {
            LOGGER.error("Error Writing Response in Version Response Advice ...", e); // Include exception in log
            throw new RuntimeException("ERROR_IN_VERSION_RESPONSE", e); // Include exception in RuntimeException
        } finally {
            LOGGER.info("Leaving Version Response Advice Before Body Write ....");
        }
    }


    private void applyVersioning(Object body, MethodParameter returnType, ServerHttpRequest request) throws NoSuchFieldException, IllegalAccessException {
        ResponseVersion responseVersion = body.getClass().getAnnotation(ResponseVersion.class);
        if (responseVersion != null) {
            Version[] versions = responseVersion.versions();
            String path = request.getURI().getPath();
            String[] pathSplit = path.split("/");
            Optional<String> versionOptional = Arrays.stream(pathSplit).filter(pathSegment -> pathSegment.matches("^v\\d+")).findFirst();

            if (versionOptional.isPresent()) {
                String version = versionOptional.get();
                for (Version v : versions) {
                    if (v.version().equals(version)) {
                        filterFieldsFromBody(body, Arrays.asList(v.fieldNamesToExclude()), version);
                        break;
                    }
                }
            }
        }
    }


    private void filterFieldsFromBody(Object body, List<String> fieldNamesToBeExcluded, String version) throws NoSuchFieldException, IllegalAccessException {
        if (body != null && fieldNamesToBeExcluded != null) { // Add null checks
            LOGGER.debug("Filtering For Response for {} for version {}", body.getClass().getSimpleName(), version);
            for (String fieldName : fieldNamesToBeExcluded) {
                try {
                    Field field = getFieldFromClassHierarchy(body.getClass(), fieldName);
                    field.setAccessible(true);
                    field.set(body, null);
                } catch (NoSuchFieldException e) {
                    LOGGER.warn("Field {} not found in class {}", fieldName, body.getClass().getSimpleName());

                }

            }
        }
    }

    private Field getFieldFromClassHierarchy(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        try {
            Field declaredField = clazz.getDeclaredField(fieldName);
            LOGGER.info("Field Found");
            return  declaredField;
        } catch (NoSuchFieldException e) {
            Class<?> superclass = clazz.getSuperclass();
            if (superclass == null) {
                throw e; // Field not found in any superclass
            }
            return getFieldFromClassHierarchy(superclass, fieldName); // Recursively search superclasses
        }
    }
}


@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ResponseVersion {

    Version[] versions();


}


@Target({})
@Retention(RUNTIME)
public @interface Version {

    String version();

    String[] fieldNamesToExclude() default {};
}
