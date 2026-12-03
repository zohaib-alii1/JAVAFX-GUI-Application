import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class Login extends Application{

	@Override
	public void start(Stage stage){

	Label l1=new Label("UserName");
	TextField tf1=new TextField();
	tf1.setPromptText("Enter your UserName");

	Label l2=new Label("Password");
	PasswordField pf1=new PasswordField();
	pf1.setPromptText("Enter your Password");	

	CheckBox c=new CheckBox("Remeber me");

	Button b=new Button("Login");

	VBox root=new VBox();
	root.getChildren().addAll(
		l1,tf1,l2,pf1,c,b);
	
	Scene scene=new Scene(root,400,400);
	
	stage.setTitle("Login form");
	stage.setScene(scene);
	stage.show();
}
public static void main(String args[]){
	launch(args);

}
}