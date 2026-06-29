
import javafx.application.Application;
import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.geometry.*;



public class App extends Application{

    @Override
    public void start(Stage primaryStage){

        //Etiquetas o textos de la pantalla
        Label Titulo = new Label("Registro de Visita");
        //Font se usa para establecer el size y la tipografia del texto
        Titulo.setFont(Font.font(null, FontWeight.BOLD, 20));
        Label Nombre = new Label ("Nombre:");
        Nombre.setFont(new Font(15));
        Label Cedula = new Label("Cedula:");
        Cedula.setFont(new Font(15));
        Label Telefono = new Label("Telefono:");
        Telefono.setFont(new Font(15));
        Label MotivoVisita = new Label("Motivo de su visita");
        MotivoVisita.setFont(new Font(15));
        Label Persona = new Label("Persona a Visitar");
        Persona.setFont(new Font(15));
        Label Fecha = new Label("Fecha:");
        Fecha.setFont(new Font(15));
        Label TipoDocumento = new Label("Indique el documento Entregado");
        TipoDocumento.setFont(Font.font(null, FontWeight.BOLD, 15));

        //Campos don se va a ingresar el texto
        TextField NombreTexto = new TextField();
        NombreTexto.setMaxWidth(300);
        TextField CedulaTexto = new TextField();
        CedulaTexto.setMaxWidth(300);
        TextField TelefonoTexto = new TextField();
        TelefonoTexto.setMaxWidth(300);
        TextField MotivoTexto = new TextField();
        MotivoTexto.setMaxWidth(300);
        TextField PersonaTexto = new TextField();
        PersonaTexto.setMaxWidth(300);
        TextField FechaTexto = new TextField();
        FechaTexto.setMaxWidth(300);
        

        //Botones
        Button btnRegistrar = new Button("Registrar");
        btnRegistrar.setCursor(Cursor.HAND);
        btnRegistrar.setPrefWidth(150);
        btnRegistrar.setPrefHeight(50);
        btnRegistrar.setFont(Font.font(null, FontWeight.BOLD, 17));

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setCursor(Cursor.HAND);
        btnLimpiar.setPrefWidth(150);
        btnLimpiar.setPrefHeight(50);
        btnLimpiar.setFont(Font.font(null, FontWeight.BOLD, 17));
        
        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setCursor(Cursor.HAND);
        btnCancelar.setPrefWidth(150);
        btnCancelar.setPrefHeight(50);
        btnCancelar.setFont(Font.font(null, FontWeight.BOLD, 17));

        //RadioButtoms

        RadioButton rbCedula = new RadioButton("Cedula");
        RadioButton rbPasaporte = new RadioButton("Pasaporte");
        RadioButton rbCarnet = new RadioButton("Carnet");


        
        //Caja de radioButons de manera horizonta
        HBox rBotones = new HBox();
        rBotones.getChildren().addAll(rbCedula, rbPasaporte,rbCarnet);
        rBotones.setAlignment(Pos.CENTER);
        HBox.setMargin(rbPasaporte, new Insets(10, 50, 10, 50));


        //Caja de los botones de manera horizontal
        HBox Botones = new HBox();
        Botones.getChildren().addAll(btnRegistrar, btnLimpiar, btnCancelar);
        Botones.setAlignment(Pos.CENTER);
        HBox.setMargin(btnLimpiar, new Insets(20, 20, 0, 20));


        //Combox para las opciones a seleccionar
        ComboBox<String> TipoPersona = new ComboBox<>();
        TipoPersona.getItems().addAll("Estudiante","Padre/Madre","Suplidor","Invitado");
        TipoPersona.setValue("Seleccione");

         //Lista de visitantes

        ListView<String> Visitantes = new ListView();
        Visitantes.getItems().addAll("Juan","Pedro","Felipe","Adny","Saul","Haniel");
        Visitantes.setMaxHeight(150);
        Visitantes.setMaxWidth(150);

      

        //Caja vertical principal
        VBox root = new VBox();
        root.getChildren().addAll(Titulo, Nombre, NombreTexto, Cedula, CedulaTexto,Telefono, TelefonoTexto, MotivoVisita, MotivoTexto,Persona, PersonaTexto,TipoPersona, TipoDocumento, rBotones ,Fecha,FechaTexto,Visitantes,Botones);

       

        
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: SkyBlue;");
        VBox.setMargin(Titulo, new Insets(10, 0, 10, 0));
        VBox.setMargin(NombreTexto, new Insets(0, 0, 10, 0));
        VBox.setMargin(CedulaTexto, new Insets(0, 0, 10, 0));
        VBox.setMargin(TelefonoTexto, new Insets(0, 0, 10, 0));
        VBox.setMargin(MotivoTexto, new Insets(0, 0, 10, 0));
         VBox.setMargin(MotivoTexto, new Insets(0, 0, 10, 0));
        VBox.setMargin(FechaTexto, new Insets(0, 0, 20, 0));
        VBox.setMargin(TipoPersona, new Insets(10, 0, 10, 0));

    
    Scene scene = new Scene(root, 600, 700);
    
    primaryStage.setTitle("Registro Visitantes");
    primaryStage.setScene(scene);
    primaryStage.show();
}
    public static void main(String[] args) throws Exception {
        launch();
    }
}
