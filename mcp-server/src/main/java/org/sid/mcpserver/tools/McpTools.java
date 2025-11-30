package org.sid.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component

public class McpTools {
    @McpTool(name="getEmployee",description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee name ") String name)
    {
        return new Employee(name,12000,4);
    }
@McpTool(description="Get All Employees")
    public List<Employee> getAllEmployees(){
        return List.of(
                new Employee("Yassine",45000,4),
                new Employee("Ayman",50000,6),
                new Employee("Mohamed",21000,7)
        );
    }
}
record Employee(String name,double salary,int seniority)
{

}