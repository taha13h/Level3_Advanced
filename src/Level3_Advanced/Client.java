package Level3_Advanced;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public   class Client {
    public static  void main(String[] args)throws Exception{
        Socket socket=new Socket("localhost",12345);
        BufferedReader in =new BufferedReader(new InputStreamReader(socket.getInputStream()));

        PrintWriter out =new PrintWriter(socket.getOutputStream(),true);
        BufferedReader userInput=new BufferedReader(new InputStreamReader(System.in));

        new Thread(()->{
            String  response;
            try {
                while ((response= in.readLine()) !=null){
                    System.out.println(response);
                }
            }catch (IOException e){
                e.printStackTrace();
            }
        }).start();


        String input;
        while ((input =in.readLine())!=null){
            out.println(input);
        }

    }
}