package com.klef.hibernate;

public class App 
{
    public static void main(String[] args) 
    {
        HQLDao dao = new HQLDao();

        // Insert
        Payment p = new Payment();
        p.setName("PhonePe");
        p.setStatus("Success");
        p.setAmount(500);

        dao.insertPayment(p);

       
        dao.deletePayment(1);
    }
}