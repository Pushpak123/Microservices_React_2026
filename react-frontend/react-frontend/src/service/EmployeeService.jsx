import axios from 'axios';

const EMPLOYEE_SERVICE_BASE_URL = "http://localhost:9191/api/v1/employees";
const EMPLOYEE_ID=152;
class EmployeeService{
    getEmployee(){
       return axios.get(EMPLOYEE_SERVICE_BASE_URL + '/' + EMPLOYEE_ID);
    }
}
export default new EmployeeService;