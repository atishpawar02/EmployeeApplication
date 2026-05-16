package com.springbootweb.tutorial.controller;

import com.springbootweb.tutorial.dto.EmployeeDTO;
import com.springbootweb.tutorial.entities.EmployeeEntity;
import com.springbootweb.tutorial.exception.ResourceNotFoundException;
import com.springbootweb.tutorial.repositories.EmployeeRepository;
import com.springbootweb.tutorial.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){

        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long employeeId){
        EmployeeDTO employeeDTO = employeeService.getEmployeeById(employeeId);
        if (employeeDTO == null) throw new ResourceNotFoundException("Employee with id " + employeeId + " was not found");
        return ResponseEntity.ok(employeeDTO);

    }

    //@ExceptionHandler(NoSuchElementException.class)//All the NoSuchElementException will in this controller class will be handled by this method
   // public ResponseEntity<String> handleEmployeeNotFoundException(NoSuchElementException noSuchElementException){
     //   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(noSuchElementException.getMessage());// This will return the message of exception from the method which throws the NoSuchElementException and also set the status of response to 404 Not Found
    //} //We have commented this exception because we are handling the exception globally in GlobalExceptionHandler class with the help of @RestControllerAdvice annotation, so that we can handle the exception globally across the application and not just in this controller class

    @PostMapping
    public ResponseEntity<EmployeeDTO> createNewEmployee(@RequestBody @Valid EmployeeDTO employeeDTO){
        EmployeeDTO savedEmployee = employeeService.createNewEmployee(employeeDTO);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO employeeDTO, @PathVariable Long employeeId){
        EmployeeDTO updatedEmployee = employeeService.updateEmployeeById(employeeId, employeeDTO);
        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    @DeleteMapping(path = "/{employeeId}")
    public ResponseEntity<Boolean> removeEmployeeById (@PathVariable Long employeeId){
        boolean gotDeleted = employeeService.removeEmployeeById(employeeId);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployeeById(@PathVariable Long employeeId, @RequestBody Map<String, Object> updates){
        EmployeeDTO employeeDTO = (employeeService.updatePartialEmployeeById(employeeId, updates));
        if (employeeDTO == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDTO);
    }



//Used below structure of directly injecting repository into controller before creating a service class
    /*private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository){//Constructor injection, no need to provide @Autowired annotation as it is optional
        this.employeeRepository = employeeRepository;
    }//Injecting a Repository bean directly in controller is not recommended we should have to create a service class which injects a bean of repository and then we can use
    //service class bean or inject service class bean in controller, but for practice purpose we are using it here

    @GetMapping("/getSecretMessage")
    public String getMessage(){
            return "Secret Message: Welcome to the Tutorial";
    }

    @GetMapping("/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable Long employeeId) {// Here also we have return Entity class directly instead of DTO which is not recommended but for practice purpose we have used it here
        return employeeRepository.findById(employeeId).orElse(null);
    }

    @GetMapping
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false) Integer age, @RequestParam(required = false) String sortBy){

        return employeeRepository.findAll();
    }

    @PostMapping
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputNewEmployee){
       return employeeRepository.save(inputNewEmployee);

    }

     */
}
