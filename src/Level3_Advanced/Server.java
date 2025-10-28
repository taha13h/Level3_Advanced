package Level3_Advanced;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

public   class Server {
    private static Set<PrintWriter>clientWriters=new HashSet<>();

    public static  void main(String[] args)throws  Exception{
        ServerSocket serverSocket=new ServerSocket(12345);
        System.out.println("Server Strated...");

        while (true){
            Socket client=serverSocket.accept();
            new Thread( new ClientHandler(client)).start();
        }
    }
    static  class ClientHandler implements Runnable{
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;
        ClientHandler(Socket socket){this.socket=socket;
        }

        @Override
        public void run() {
            try{
                in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out=new PrintWriter(socket.getOutputStream(),true);
                synchronized (clientWriters){clientWriters.add(out);}
                String message;

                while ((message=in.readLine())!=null){
                    synchronized (clientWriters){
                        out.println(message);
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
    }

}