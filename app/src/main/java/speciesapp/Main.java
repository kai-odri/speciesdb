package speciesapp;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;
import speciesapp.controller.LoginServlet;

public class Main {
    public static void main(String[] args) throws Exception {
        int port = 8080; // default port, can override with --port=xxxx

        // basic cli flag parsing – lets u pass a diff port if u want
        for (String arg : args) {
            if (arg.startsWith("--port=")) {
                try {
                    port = Integer.parseInt(arg.substring("--port=".length()));
                } catch (NumberFormatException e) {
                    System.err.println("Invalid port flag: " + arg); // warn on bad port
                    System.exit(1); // and then quit
                }
            }
        }

        System.out.println("Starting embedded Jetty server on port " + port); 

        Server server = new Server(port); // make jetty server on that port

        WebAppContext context = new WebAppContext(); // makes webapp ctx to load jsp etc

        // set all the WebAppContext properties
        context.setContextPath("/"); //this is the project root with ./gradlew
        context.setResourceBase("src/main/webapp"); // path to jsp files etc
        context.setDescriptor("src/main/webapp/WEB-INF/web.xml"); // servlet mapping info
        context.setParentLoaderPriority(true); // use parent classloader first
        context.addServlet(LoginServlet.class, "/login"); // wire in login servlet

        // this flag lets jsp lib jars load properly in jetty
        context.setAttribute("org.eclipse.jetty.server.webapp.ContainerIncludeJarPattern", ".*/.*\\.jar$");

        // where compiled jsp files go
        context.setTempDirectory(new java.io.File("build/tmp/jsp"));

        // disable dir listings + turn on dev mode (jsp recompiles faster)
        context.setInitParameter("org.eclipse.jetty.servlet.Default.dirAllowed", "false");
        context.setInitParameter("development", "true");

        server.setHandler(context); // set the webapp handler
        server.start(); // boot it up

        System.out.println("Jetty server running at: http://localhost:" + port);
        server.join(); // wait forever, keeps server running
    }
}

