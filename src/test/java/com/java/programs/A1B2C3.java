package com.java.programs;

class A1B2C3{

public static void main(String[] args) {

    StringBuilder stringBuilder = new StringBuilder();
    

for(int i=0;i<26;i++){

    char c = (char) ('A'+i);
    int num = i+1;

    //stringBuilder.append(c).append(num);
    System.out.printf("%c%d", c,num);
}
System.out.println();

//System.out.println(stringBuilder.toString());
int num=1;
for(char i = 'A';i<='Z';i++){

    System.out.print(i);
    System.out.print(num);
    num++;
}


}


}