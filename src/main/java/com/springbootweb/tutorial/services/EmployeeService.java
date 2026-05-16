package com.springbootweb.tutorial.services;

import com.springbootweb.tutorial.configs.ModelConfig;
import com.springbootweb.tutorial.dto.EmployeeDTO;
import com.springbootweb.tutorial.entities.EmployeeEntity;
import com.springbootweb.tutorial.repositories.EmployeeRepository;
import org.aspectj.util.Reflection;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;


import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
   private final ModelMapper modelMapper;// injected a Bean of ModelMapper returned from config class using constructor injection

    public  EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper){
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO getEmployeeById(Long id){
      EmployeeEntity employeeEntity =  employeeRepository.findById(id).orElse(null);
      if (employeeEntity == null) {
          return null;
      }
      return modelMapper.map(employeeEntity, EmployeeDTO.class);//mapping the DTO with entity using ModelMapper which is a maven library to map the entity to DTO

    }

    public List<EmployeeDTO> getAllEmployees(){
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        return employeeEntities //We used stream here because ModelMapper is designed to map one object into another type and therefore
                .stream() // we are converting it into a stream first because we have given a whole list and not a single object
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))//and telling here that convert each employeeEntity one by one into EmployeeDto
                .collect(Collectors.toList());// and collecting a list of converted EmployeeDTO so that it can be returned
    }

    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO){
        EmployeeEntity toSaveEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);// As we are taking EmployeeDTO from client and not an Entity therefore we are first converting the client request into Entity first
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(toSaveEntity);//Then we are saving that entity into DB with the reference of EmployeeEntity
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);//and again we are converting the saved entity into DTO so that it can be returned as DTO and not the entity
    }

    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO){
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity saveEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }

    public boolean isExistById(Long employeeId){// We have created this method, so that we dont have to repeat the same code to check if id is present or not in every method, just call this method and it will return whether id is present or not
        return employeeRepository.existsById(employeeId);
    }

    public boolean removeEmployeeById(Long employeeId){
        boolean exists = isExistById(employeeId);
        if (!exists) return false;
            employeeRepository.deleteById(employeeId);
            return true;

    }

    public EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates){//Here we took key type as String and Value type as Object because we dont know what ype of input does client give as value thats why we used Object for Value like "name": "Atish" or "age": 27
        boolean exists = isExistById(employeeId); // Checking if the empl id provided by client is present or not in db
        if (!exists) return null; //If not present then returning null
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).orElse(null);//Here also checking the empl id, if present or else return null
        updates.forEach((field, value) -> {// Here finding the fields that needs to be updated with value for the key(String) and value(Object) provided by client and here we named key as field which might be anything like name, age, etc
            Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, field);
            fieldToBeUpdated.setAccessible(true);// once the field has got, we are setting accessible true because the fields are private at entity class and therefore need to be accessible first
            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);// After making the field accessible, we are updating the value in the field that find in employeEntity class
        });
        return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);// Here we are mapping the entity class to DTO by returning the saved entity as DTO to the client

    }

}
