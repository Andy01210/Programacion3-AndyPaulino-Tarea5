
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.scene.text.*;
import javafx.stage.*;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;


public class App extends Application{

    @Override
    public void start(Stage primaryStage){

        Label Titulo = new Label("Sistema de perfil de estudiantes");
        Titulo.setFont(Font.font(null, FontWeight.BOLD, 20));

        Label Matricula = new Label("Matricula");
        Label Nombre = new Label("Nombre");
        Label Carrera = new Label("Carrera");
        Label Correo = new Label("Correo");
        Label Telefono = new Label("Telefono");
        Label Direccion = new Label("Direccion");
        Label Materias = new Label("Materias Inscritas");

        Label fototexto = new Label("Foto");

        Materias.setFont(Font.font(null, FontWeight.BOLD, 15));
        

        TextField TextoMatricula = new TextField();
        TextoMatricula.setMaxHeight(150);
        TextoMatricula.setMaxWidth(150);
        TextField TextoCarrera = new TextField();
        TextoCarrera.setMaxHeight(150);
        TextoCarrera.setMaxWidth(150);
        TextField TextoNombre= new TextField();
        TextoNombre.setMaxHeight(150);
        TextoNombre.setMaxWidth(150);
        TextField TextoCorreo= new TextField();
        TextoCorreo.setMaxHeight(150);
        TextoCorreo.setMaxWidth(150);
        TextField TextoTelefono = new TextField();
        TextoTelefono.setMaxHeight(150);
        TextoTelefono.setMaxWidth(150);
        TextField TextoDireccion = new TextField();
        TextoDireccion.setMaxHeight(150);
        TextoDireccion.setMaxWidth(150);

        TextField Observaciones = new TextField();
        Observaciones.setPromptText("Observaciones a mejorar");
        Observaciones.setMaxHeight(300);
        Observaciones.setMaxWidth(300);

        //Margenes

        VBox.setMargin(Titulo, new Insets(0, 0, 10, 0));
        VBox.setMargin(TextoMatricula, new Insets(0, 0, 20, 0));
        VBox.setMargin(TextoNombre, new Insets(0, 0, 20, 0));
        VBox.setMargin(TextoCorreo, new Insets(0, 0, 20, 0));
        VBox.setMargin(TextoCarrera, new Insets(0, 0, 20, 0));
        VBox.setMargin(Observaciones, new Insets(0, 0, 20, 0));
        VBox.setMargin(TextoTelefono, new Insets(0, 0, 20, 0));
        VBox.setMargin(Materias, new Insets(0, 0, 10, 0));

        
       //Circulo de foto

       Circle  foto = new Circle(40);
       foto.setFill(Color.web("White"));
       foto.setStroke(Color.web("Black"));
       StackPane FotoAlum = new StackPane(foto, fototexto);
 
       

        ComboBox<String> Semestre = new ComboBox();
        Semestre.getItems().addAll("Enero-Abril", "Mayo-Agosto", "Septiembre-Diciembre");
        Semestre.setValue("Semestre");
        VBox.setMargin(Semestre, new Insets(10, 0, 20, 0));
        Semestre.setMaxHeight(200);
        Semestre.setMaxWidth(200);

        //Botono

        Button Guardar = new Button("Guardar");
        Guardar.setFont(Font.font(null, FontWeight.BOLD, 15));
        Guardar.setCursor(Cursor.HAND);


        Button Actualizar = new Button("Actualizar");
        Actualizar.setFont(Font.font(null, FontWeight.BOLD, 15));
        Actualizar.setCursor(Cursor.HAND);
       

        Button Imprimir = new Button("Imprimir");
        Imprimir.setFont(Font.font(null, FontWeight.BOLD, 15));
        Imprimir.setCursor(Cursor.HAND);

        HBox Botones = new HBox();
        Botones.getChildren().addAll(Guardar, Actualizar, Imprimir);
        Botones.setAlignment(Pos.CENTER);
        HBox.setMargin(Actualizar, new Insets(20, 30, 30, 30));

        //Lista de personas

        ListView<String> ListaAgregados = new ListView();
        ListaAgregados.getItems().addAll("Materia 1","Materia 2","MAteria 3","MAteria 4","Materia 4","MAteria 5", "MAteria 6");
        
        ListaAgregados.setMaxHeight(600);
        ListaAgregados.setMaxWidth(150);
            

        



        VBox root = new VBox();
        root.getChildren().addAll(Titulo, FotoAlum, Matricula, TextoMatricula, Nombre, TextoNombre, Carrera, TextoCarrera, Correo, TextoCorreo, Telefono, TextoTelefono, Direccion, TextoDireccion, Semestre,Observaciones, Materias, ListaAgregados, Botones );
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: lightgray;");
        Scene scene = new Scene(root, 600, 750);
        
        primaryStage.setTitle("Registro de Estudiantes");
        primaryStage.setScene(scene);
        primaryStage.show();
        
    }
    public static void main(String[] args) throws Exception {
       launch();
    }
}
