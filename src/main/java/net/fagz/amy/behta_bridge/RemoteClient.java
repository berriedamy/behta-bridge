package net.fagz.amy.behta_bridge;

import java.net.*;
import java.io.*;

public class RemoteClient {
	Socket socket;
	DataOutputStream out;
	String ip;
	int port;
	public RemoteClient(String ip, int port) {
		this.port = port;
		this.ip = ip;
	}
	public void connect() {

		try {
			socket = new Socket("127.0.0.1", 5567);
			out = new DataOutputStream(socket.getOutputStream());

//			BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

//			System.out.println("Connected");

//			String message;

			// Send messages to the server
//			while ((message = input.readLine()) != null) {
//
//				out.writeUTF(message);
//				out.flush();
//
//				if (message.equals("Over")) {
//					break;
//				}
//			}

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
	public void writeLine(String line) throws IOException {
		out.writeUTF(line);
		out.flush();
	}
}
