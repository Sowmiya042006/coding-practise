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
public class single
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        TeamLeader tl=new TeamLeader();
        tl.dept="software";
        tl.teamsize=5;
        tl.managingdept();
        tl.leadTeam();
    }
}