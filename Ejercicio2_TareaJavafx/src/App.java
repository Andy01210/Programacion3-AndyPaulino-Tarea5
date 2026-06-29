import javafx.application.Application;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.*;



public class App extends Application{

    @Override
    public void start(Stage primaryStage){

        //Apartados
        Label Titulo = new Label("Sistema de registro de productos");
        Titulo.setFont(Font.font(null, FontWeight.BOLD, 30));
        Label CodigoProducto = new Label("Codigo Producto");
        Label NombreProducto = new Label("Nombre del producto");
        Label CategoriaProducto = new Label("Categoria");
        Label PrecioProducto = new Label("Precio");
        Label CantidadProducto = new Label("  Cantidad");
        Label ProveedorProducto = new Label("Proveedor");

        //Cajas de texto

        TextField TextoCodigo = new TextField();
        TextField TextoNombre = new TextField();
        TextField TextoCategoria = new TextField();
        TextField TextoPrecio = new TextField();
        TextField TextoCantidad = new TextField();
        TextField TextoProveedor = new TextField();

        //Primer bloque
        HBox HB1 = new HBox();
        HB1.getChildren().addAll(CodigoProducto, NombreProducto, CategoriaProducto);
        HBox.setMargin(NombreProducto, new Insets(0, 85, 10, 60));
        HB1.setAlignment(Pos.CENTER);

        //Segundo bloque

        HBox HB2 = new HBox();
        HB2.getChildren().addAll(TextoCodigo, TextoNombre, TextoCategoria);
        HBox.setMargin(TextoNombre, new Insets(10, 10, 10, 10));
        HB2.setAlignment(Pos.CENTER);

         //Tercer bloque
        HBox HB3 = new HBox();
        HB3.getChildren().addAll(PrecioProducto, CantidadProducto, ProveedorProducto);
        HBox.setMargin(CantidadProducto, new Insets(10, 120, 10, 120));
        HB3.setAlignment(Pos.CENTER);

        //Cuarto bloque

        HBox HB4 = new HBox();
        HB4.getChildren().addAll(TextoPrecio, TextoCantidad, TextoProveedor);
        HBox.setMargin(TextoCantidad, new Insets(20, 10, 20, 10));
        HB4.setAlignment(Pos.CENTER);

        //checkBox

        CheckBox ProductoPrecedero = new CheckBox("Producto Precedero");
        CheckBox Refrigeracion = new CheckBox("Requiere Refrigeracion");
        CheckBox ProductoImportado = new CheckBox("ProductoImportado");

        //ComboBox

        ComboBox<String> Estado = new ComboBox<>();
        Estado.getItems().addAll("Disponible", "Agotado", "Bajo Invernadero");
        Estado.setValue("Seleccion");
        Estado.setMaxHeight(150);
        Estado.setMaxWidth(150);
    

        //sexto Bloque

        HBox HB6 = new HBox();
        HB6.getChildren().addAll(ProductoPrecedero, Refrigeracion, ProductoImportado);
        HBox.setMargin(Refrigeracion, new Insets(20, 10, 20, 10));
        HB6.setAlignment(Pos.CENTER);

        //Botones

        Button btnGuardar = new Button("Guardar");
        btnGuardar.setCursor(Cursor.HAND);
        btnGuardar.setPrefHeight(50);
        btnGuardar.setPrefWidth(100);
        btnGuardar.setFont(Font.font(null, FontWeight.BOLD, 15));
       
        Button btnSalir = new Button("Salir");
        btnSalir.setCursor(Cursor.HAND);
        btnSalir.setPrefHeight(50);
        btnSalir.setPrefWidth(100);
        btnSalir.setFont(Font.font(null, FontWeight.BOLD, 15));
        
        Button btnEditar = new Button("Editar");
        btnEditar.setCursor(Cursor.HAND);
        btnEditar.setPrefHeight(50);
        btnEditar.setPrefWidth(100);
        btnEditar.setFont(Font.font(null, FontWeight.BOLD, 15));
        
        Button btnBuscar = new Button("Eliminar");
        btnBuscar.setCursor(Cursor.HAND);
        btnBuscar.setPrefHeight(50);
        btnBuscar.setPrefWidth(100);
        btnBuscar.setFont(Font.font(null, FontWeight.BOLD, 15));

        //Septimo Bloque

        HBox HB7 = new HBox();
        HB7.getChildren().addAll(btnGuardar, btnEditar,btnBuscar,  btnSalir);
        HBox.setMargin(btnEditar, new Insets(20, 0, 20, 10));
        HBox.setMargin(btnBuscar, new Insets(20, 10, 20, 10));
        HB7.setAlignment(Pos.CENTER);


        //Tabla

        TableView<String> Tabla = new TableView<>();

        TableColumn<String, String> colCodigo = new TableColumn<>("Código");
        TableColumn<String, String> colProducto = new TableColumn<>("Producto");
        TableColumn<String, String> colCategira = new TableColumn<>("Categoría");
        TableColumn<String, String> colPrecio= new TableColumn<>("Precio");
        TableColumn<String, String> colCantidad= new TableColumn<>("Cantidad");
        TableColumn<String, String> colEstado = new TableColumn<>("Estado");

        Tabla.getColumns().addAll(colCodigo,colProducto,colCategira,colPrecio,colCantidad,colEstado);
        


       //Caja Principal
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(Titulo, HB1, HB2, HB3, HB4,Estado, HB6, Tabla, HB7);
        VBox.setMargin(Titulo, new Insets(0, 0, 60, 0));

        Scene scene = new Scene(root, 500, 600);

        root.setStyle("-fx-background-color: beige;");
        primaryStage.setScene(scene);
        primaryStage.setTitle("Productos");
        primaryStage.show();
    }
    public static void main(String[] args) throws Exception {
        launch();
    }
}
