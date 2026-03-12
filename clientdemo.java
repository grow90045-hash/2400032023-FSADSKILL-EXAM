package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;

public class ClientDemo
{
 public static void main(String[] args)
 {

  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert Record
  Invoice inv1 = new Invoice("Laptop Purchase", new Date(), "Paid", 50000);
  Invoice inv2 = new Invoice("Mobile Purchase", new Date(), "Pending", 20000);

  session.save(inv1);
  session.save(inv2);

  tx.commit();

  // HQL Query without WHERE clause
  Query q = session.createQuery("from Invoice");

  List<Invoice> list = q.list();

  for(Invoice i : list)
  {
   System.out.println(
   i.getId()+" "+
   i.getName()+" "+
   i.getDate()+" "+
   i.getStatus()+" "+
   i.getAmount());
  }

  session.close();
  sf.close();
 }
}