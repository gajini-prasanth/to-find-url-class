import java.net.*; 
public class gpUrlClass {  
public static void main(String str[]) { 
try {  URL u = new URL("https://www.erodesengunthar.ac.in/teresults/2024/index.html"); 
            System.out.println("Protocol: " + u.getProtocol()); 
            System.out.println("Host: " + u.getHost()); 
            System.out.println("Port: " + u.getPort()); 
            System.out.println("Default Port: " + u.getDefaultPort()); 
            System.out.println("File: " + u.getFile()); 
            System.out.println("Path: " + u.getPath()); 
            System.out.println("Query: " + u.getQuery()); 
            System.out.println("User Info: " + u.getUserInfo()); 
            System.out.println("Reference: " + u.getRef()); 
        } catch (MalformedURLException ae) { 
            System.out.println("URL Not Found"); 
        } 
    } 
} 
