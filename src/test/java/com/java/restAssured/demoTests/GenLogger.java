package com.java.restAssured.demoTests;

import static org.hamcrest.Matchers.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;


import static io.restassured.RestAssured.*;
public class GenLogger {

String url = "http://epsrpt2.adminconsole.net/api/GenLogger";

LocalDateTime currentDateTime = LocalDateTime.now();
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
String formattedDateTime = currentDateTime.format(formatter);

String indate = formattedDateTime;
String modifieddate = formattedDateTime;
String sender = "GenLogger.exe";
String filename = "18-03-2025.dat";
String filepath = "C:\\ProgramData\\Net Protector\\NpbkpN\\18-03-2025.dat";
String filedata = "C:\\Users\\Sidh\\DOWNLOADS\\HEADER-05.DLL#134144#17:41:07#WORM.78863A0B3576.N { zvmonnt }#EC45A033AA583227A8CE72E1674AE9FD_134144";
String key = "X-F82421ED20";
String corpId = "PUN-N5281";
int yyyydd=202504;

String finalPostString = indate+"|"+modifieddate+"|"+sender+"|"+filename+"|"+filepath+"|"+filedata+"|"+key+"|"+corpId+"|"+yyyydd;

@Test
void PostBkpData(){

    baseURI = url;

   // HashMap<String , String > requestBody = new HashMap<>();
   // requestBody.put("data", finalPostString);

   System.out.println(finalPostString);

    given()
       .contentType("multipart/form-data")
     // .contentType(ContentType.JSON)
       //.contentType(ContentType.MULTIPART)
      // .queryParam("data", finalPostString)
       .multiPart("data",finalPostString)
      // .formParam("data", finalPostString)
       // .urlEncodingEnabled(true)   
        
        //.body(requestBody)
    .when()
        .post()
    .then()
        .assertThat().body("message",equalTo("Data Inserted Successfully."))
        .assertThat().body("status",equalTo(true))
        .log().all();

//System.out.println(requestBody.toString());
}
    
}
