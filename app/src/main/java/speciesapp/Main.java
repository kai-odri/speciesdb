package speciesapp;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;
import speciesapp.controller.LoginServlet;

public class Main {
    public static void main(String[] args) throws Exception {
        int port = 8080;

        // CLI flag parsing
        for (String arg : args) {
            if (arg.startsWith("--port=")) {
                try {
                    port = Integer.parseInt(arg.substring("--port=".length())); // can specify a port default is 8080
                } catch (NumberFormatException e) {
                    System.err.println("Invalid port flag: " + arg);
                    System.exit(1);
                }
            }
        }

        System.out.println("Starting embedded Jetty server on port " + port); 
        Server server = new Server(port); //create new server object on port

        WebAppContext context = new WebAppContext();  //webappcontext to serve jsps

        context.setContextPath("/");
        context.setResourceBase("src/main/webapp");
        context.setDescriptor("src/main/webapp/WEB-INF/web.xml");
        context.setParentLoaderPriority(true);
        context.addServlet(LoginServlet.class, "/login");

        // required for JSP support in jetty?
        context.setAttribute("org.eclipse.jetty.server.webapp.ContainerIncludeJarPattern", ".*/.*\\.jar$");

        // set temp directory for compiled JSPs
        context.setTempDirectory(new java.io.File("build/tmp/jsp"));

        // enable directory listing off and development mode
        context.setInitParameter("org.eclipse.jetty.servlet.Default.dirAllowed", "false");
        context.setInitParameter("development", "true");

        server.setHandler(context);
        server.start();

        System.out.println("Jetty server running at: http://localhost:" + port);
        server.join();
    }
}

