package com.Batman.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.Batman.service.IWishService;

@Controller
public class WishController {
	
	@Autowired
	private IWishService service;
	
	
    @RequestMapping(value = "/",method = RequestMethod.GET)         
	public String showHome() {
		return "home";//If return is String dispatcherservlet identifies this as the Logical View Name(LVN)
	}
    
	/* THIS IS A LEGACY APPROACH
	 * @RequestMapping(value = "/wish",method = RequestMethod.GET) public
	 * ModelAndView showMessage() {//data is kept in the model by default request
	 * scope String message = service.generateMessage(); ModelAndView modelAndView =
	 * new ModelAndView(); modelAndView.addObject("msg", message);//key value pair
	 * modelAndView.setViewName("display"); return modelAndView;// if mav the ds
	 * only takes the viewname as LVN and it won't touch the model data }
	 */
    @RequestMapping(value = "/wish",method = RequestMethod.GET)  //this method is good as it is non-invasive ->loosely coupled to the environment       
   	public String showMessage(/*Model model*/Map<String, Object> model) {//Since the model implementation class "BindingAwareModelMap" related to Map we can directly use that
    	//instead of explicitly creating the object w can use an object of an Implementation class of a  Interface called "Model" by the DS
    	String message = service.generateMessage();
//  .  	model.addAttribute("msg", message);
    	model.put("msg", message);//keeping string is always good
    	
   		return "display";
   	}
}
