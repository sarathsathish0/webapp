package com;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
@GetMapping (value="/get")
public String gethello () {
	return "Hello World";
}

	@GetMapping (value="/getname/{a}") 
	public String getName(@PathVariable String a) {
	return "Hello"+a;
}


@ GetMapping(value="/getlogin")
public String getLogin (@RequestParam String username, @RequestParam String password) 
{
	
if(username.equals("onesoft") && password.equals("onesoft@9040")) {
	return "Access Verified";
}
else {
	return "Access Denied";
}
}


@GetMapping (value="/getSingleObject")
public Employee getvalue ( @RequestBody Employee a) 
{
return a;
}





@GetMapping (value="/getMultipleObject")
public List<Employee> getvalue ( @RequestBody List<Employee> a) 
{
return a;
}


@GetMapping(value="/getMaxObject")
public Employee getMaxValue(@RequestBody List<Employee> b) {

	return  b.stream().max(Comparator.comparing(Employee::getSalary)).get();
}


@GetMapping(value="/getAbove25000")
public List<Employee> getMaxValues(@RequestBody List<Employee> c) {
	
	return c.stream().filter(x->x.getSalary()>25000).collect(Collectors.toList());
}


@GetMapping(value="/getbrandAscending")
public List<Employee> getbrandAscending (@RequestBody List<Employee> d) {

return  d.stream().sorted(Comparator.comparing(Employee::getName)).collect(Collectors.toList());
}


@GetMapping(value="/getListInteger") 
public List<Integer> geInteger(@RequestParam List<Integer> e) {
	return e;
 
}


@GetMapping(value="/getsumInteger") 
public int sumInteger(@RequestParam List<Integer> f) {
	int sum=0;
	for(Integer x:f) {
		sum=sum+x;
	}
		
	return sum; 
}
}



