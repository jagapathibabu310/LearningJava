package Hibernate;

public class Hibernate {
/*
        Hibernate is ORM framework. ORM means Object Relational Mapping.

        Why do we need it?
            Let's talk about java, java is an Object-Oriented Programming language everything in that is object.

         Hibernate provides lots of features like productivity; it is easier to maintain the hibernate code,
            easy to port to different databases and performances like caching and optimization is works smooth
            with hibernating.

            To save an object using hibernate, follow these steps:
            → Configuration cfg = new Configuration();
            → SessionFactory sf = cfg.buildSessionFactory(); sessionfactory is an interface we can't create object directly
            → Session session = sf.openSession();  session is an interface we can't create object directly
            then we save session.save(); for more details refer HibernateProjectDemo.


           Eager fetching and Lazy fetching:
            by default, hibernate works on lazy fetching.
            If we want eager, we need to mention it like this @onetomany(fetch = fetchType.EAGER)

            Caching:
            SQL → Structured Query Language ⇒ Crud operations. E.g.: SELECT * FROM students;
            HQL → Hibernate Query Language ⇒ here we instead of table name we use entity name, instead of column
                                               here we use name of property. E.g.: FROM student;

 */
}
