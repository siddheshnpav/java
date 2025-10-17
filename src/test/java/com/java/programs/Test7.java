package com.java.programs;

public class Test7 {

    public static void main(String[] args) {

        int x = 5;
        int y = 6;

        x++; // 5
        // ++x; //7
        y++; // 6

        System.out.println(x++ + ++x);
        System.out.println(x++ + y++);

        System.out.println(9.0 / 0.0);
        System.out.println(0.0 / 0.0);

        // System.out.println(1/0);

        String str = "prem";
        String str4 = "Aru";

       String str2 = new String("prem");

        //String str2 = "prem";

        System.out.println(str.hashCode());
        System.out.println(str2.hashCode());
        System.out.println(str);
        System.out.println(str2);
        System.out.println(str==str2);
        System.out.println(str.equals(str2));

        str = str.concat(str4); //PremAru

        str4 =  str.substring(0,str.length()-str4.length()); //7-3 =4

        str = str.substring(str4.length());

      //  System.out.println(str.substring(0,3));

        System.out.println("value of str " +str);
        System.out.println(str4);

        String key ="E-FAE53A80D4";

        System.out.println(key.substring(0,2));

        String [] keysSplit =key.split("-");
        System.out.println(keysSplit[0]);

        String s = "Madgaonkar";

        System.out.println(s.length());
        System.out.println(s.indexOf("d"));

        String s1 ="siddhesh";
       // String s2 =s1.replace("s", "S");
       String s2 = s1.replace("s", "S").intern();

        String s3="SiddheSh";

        System.out.println(s2==s3);
        System.out.println(s2.hashCode()==s3.hashCode());
        System.out.println(s3.hashCode());
     

    }

}
