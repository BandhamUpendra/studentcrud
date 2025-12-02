package com.springpro.springboot_upendraBackend.StudentServiceImpl;

import com.springpro.springboot_upendraBackend.entity.StudentEntity.EmployeeEntity;
import com.springpro.springboot_upendraBackend.repository.StudentRepository.EmployeeRepository;
import com.springpro.springboot_upendraBackend.service.StudentService.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;

public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    private  double CalculateTax (double salary) {
        if (salary <= 1200000) {
            return 0;
        } else if (salary > 1200000 && salary <= 2400000) {
            return salary * 0.05;

        } else if (salary > 2400000 && salary <= 5000000) {
            return salary * 0.10;
        } else {
            return salary * 0.15;
        }
    }
    private  double calculateBonus(double salary,int experiance){
        if(experiance>=5){
            return  salary*0.50;
        } else if (experiance>=3) {
            return salary*0.30;

        }else {
            return salary*0.15;
    }

    }
    private void  promotion(EmployeeEntity employee){
       /* if (employee.getExperience() >= 5 && employee.getSalary() < 1200000) {
            employee.setSalary(employee.getSalary+100000);
            employee.setRole("senior"+employee.getRol);
        } else if (employee.getExperience() >= 3 && employee.getSalary() < 700000) {
            employee.setSalary(employee.getSalary+100000);

        }else if (employee.getExperience() >= 2 && employee.getSalary() < 500000) {
            employee.setSalary(employee.getSalary+50000);

        }*/
    }




    @Override
    public EmployeeEntity saveEmployee(EmployeeEntity employee) {

return employee;
    }
}
