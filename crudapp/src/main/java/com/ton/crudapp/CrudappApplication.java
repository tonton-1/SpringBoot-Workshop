package com.ton.crudapp;

import com.ton.crudapp.entity.Person;
import com.ton.crudapp.repository.PersonDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CrudappApplication {

	public static void main(String[] args) {

		SpringApplication.run(CrudappApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(PersonDAO dao){
		return args->{
			System.out.println("Hello world crud app!");
		//	saveData(dao);
//			deleteData(dao);
//			findUserId(dao);
			//getAllData(dao);
			updateData(dao);
		};

	}
	public void saveData(PersonDAO dao){
		Person obj1=new Person("โจ","ใจดี");
		dao.save(obj1);

		System.out.println("Insert complete");
	}

	public void deleteData(PersonDAO dao){
		int id = 3;
		dao.delete(id);
		System.out.println("Delete complete");
	}
	public void findUserId(PersonDAO dao){
		int id = 1;
		Person person = dao.findUser(id);
		System.out.println(person);

	}
	public void getAllData(PersonDAO dao){
		List<Person> data = dao.getAll();
		for (Person person : data){
			System.out.println(person);
		}
	}

	public void updateData(PersonDAO dao){
		int id = 4;
		Person myPerson = dao.findUser(id);
		myPerson.setFname("Joseph");
		myPerson.setLname("Jostar");

		dao.update(myPerson);
		System.out.println("updated");
	}
}
