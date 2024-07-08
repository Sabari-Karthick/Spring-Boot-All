package com.batman.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import com.batman.model.User;
import com.batman.repository.UserRepository;

import co.elastic.clients.elasticsearch._types.query_dsl.Operator;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    public List<User> listAll() {
         return userRepository.findAll();
    }

    public User save(User user) {
        return this.userRepository.save(user);
    }

    public long count() {
        return this.userRepository.count();
    }

    public List<User> search(String keywords) {
      //  Float nonExistingBoost = null; // even though it exists in SpringBoot, ElasticSearch has no boost for this type of query
        // when you analyze what matchQuery returns, it also has nothing related to boost
      //  Query query = QueryBuilders.matchQuery("country", keywords, Operator.Or, nonExistingBoost)._toQuery();
        NativeQuery nativeQuery = NativeQuery.builder().withQuery(q -> q.match(m -> m.field("country").query(keywords).operator(Operator.Or).boost(null))).build();
        //Without n-gram matchphraseprefix is used which is slower and under utilization of ES
        SearchHits<User> result = elasticsearchOperations.search(nativeQuery, User.class);
        return result.stream().map(SearchHit::getContent).collect(Collectors.toList());
    }
}