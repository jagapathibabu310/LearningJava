enum Status
{
//    enums are constants
    Running, Failed, Pending, Success;
}

public class EnumDemo
{
    public static void main(String args[])
    {
//        Status status = Status.Success;
//        System.out.println(status.ordinal());
//        Status[] status = Status.values();
//        for(Status s : status)
//            System.out.println(s + " : " + s.ordinal());

//        using if else
        Status status = Status.Success;
        if(status == Status.Running)
            System.out.println(" All good ");
        else if (status == Status.Failed)
            System.out.println(" Try Again ");
        else if (status == Status.Pending)
            System.out.println(" Please wait");
        else
            System.out.println(" Done ");
    }
}
