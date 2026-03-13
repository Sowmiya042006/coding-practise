package inheritance;

import java.util.*;
class Manager
{
    String dept;
    void managingdept()
    {
        System.out.println("dept:"+dept);
    }
}
class TeamLeader extends Manager
{
    int teamsize;
    void leadTeam()
    {
        System.out.println("Leadteam: "+teamsize);
    }
}
class Employee extends TeamLeader
{
    String name;
    void details()
    {
        System.out.println("Name"+name);
    }
}
public class multiple
{
    public static void main(String[] args)
    {
        Employee e=new Employee();
        e.name="Alice";
        e.dept="software";
        e.teamsize=5;
        e.managingdept();
        e.leadTeam();
        e.details();
    }
}
