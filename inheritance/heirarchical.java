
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
class Employee extends Manager
{
    String name;
    void details()
    {
        System.out.println("Name:"+name);
    }
}
public class heirarchical
{
    public static void main(String[] args)
    {
        Employee e=new Employee();
        TeamLeader tl=new TeamLeader();
        e.name="Alice";
        e.dept="software";
        e.details();
        tl.teamsize=5;
        e.managingdept();
        tl.leadTeam();
        tl.managingdept();
        
    }
}
