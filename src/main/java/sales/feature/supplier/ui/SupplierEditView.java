package sales.feature.supplier.ui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import sales.feature.base.validation.ValidationMessages;
import sales.feature.supplier.validation.SupplierData;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

import static sales.feature.base.ui.helpers.JavaFXUtils.addValidatedFieldToGrid;


public class SupplierEditView {


    public record ViewModel(
            int supplierId,
            String companyName,
            String contactName,
            String contactTitle,
            String phone,
            ValidationMessages messages,
            BiConsumer<Integer, SupplierData.Unvalidated> onUpdate,
            Consumer<Integer> onDelete
    ) {}


    public static Node createScene(ViewModel viewModel) {

        var grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        var companyNameTextField = new TextField(viewModel.companyName());

        addValidatedFieldToGrid(
                "Company Name",
                companyNameTextField,
                grid,
                0,
                viewModel.messages().get("companyName")
        );

        var contactNameTextField = new TextField(viewModel.contactName());

        addValidatedFieldToGrid(
                "Contact Name",
                contactNameTextField,
                grid,
                1,
                viewModel.messages().get("contactName")
        );

        var contactTitleTextField = new TextField(viewModel.contactTitle());

        addValidatedFieldToGrid(
                "Contact Title",
                contactTitleTextField,
                grid,
                2,
                viewModel.messages().get("contactTitle")
        );

        var phoneTextField = new TextField(viewModel.phone());

        addValidatedFieldToGrid(
                "Phone Number",
                phoneTextField,
                grid,
                3,
                viewModel.messages().get("phone")
        );

        var pane = new BorderPane();
        pane.setCenter(grid);

        var updateButton = new Button("Update");

        updateButton.setOnAction(event ->
                viewModel.onUpdate().accept(
                        viewModel.supplierId(),
                        new SupplierData.Unvalidated(
                                companyNameTextField.getText(),
                                contactNameTextField.getText(),
                                contactTitleTextField.getText(),
                                phoneTextField.getText()
                        )
                )
        );

        var spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox hbox;

        if (viewModel.onDelete() != null) {

            var deleteButton = new Button("Delete");

            deleteButton.setOnAction(event ->
                    viewModel.onDelete().accept(viewModel.supplierId())
            );

            hbox = new HBox(deleteButton, spacer, updateButton);

        } else {

            hbox = new HBox(spacer, updateButton);
        }

        hbox.setPadding(new Insets(10));
        pane.setBottom(hbox);

        return pane;
    }
}