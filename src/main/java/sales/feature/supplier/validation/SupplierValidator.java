package sales.feature.supplier.validation;

import sales.core.Supplier;
import sales.feature.base.validation.ValidationMessages;
import sales.feature.category.validation.CategoryData;
import sales.feature.category.validation.CategoryValidator;

import java.util.List;

public class SupplierValidator {
    /**
     * Represents the result of category validation, either 'pass' or 'fail'
     */
    public sealed interface Result {
        /**
         * If validation passes, the result includes the validated category data
         * @param validatedSupplierData The validated category data
         */
        record Pass(SupplierData.Validated validatedSupplierData) implements Result {}

        /**
         * If validation fails, the result includes the validation messages
         * @param messages The validation messages
         */
        record Fail(ValidationMessages messages) implements Result {}
    }

    /**
     * Returns a Result object indicating whether the given unvalidated category data is valid or not
     * @param s The unvalidated category data to validate
     * @return Either a Pass(CategoryData.Validated) or a Fail(ValidationMessages)
     */
    public static Result validate(SupplierData.Unvalidated s) {
        var messages = new ValidationMessages();

        if (s.companyName().isBlank()) {
            messages.add("companyName", "Company name is required.");
        }

        if (s.contactName().isBlank()) {
            messages.add("contactName", "Contact name is required.");
        }

        if (s.phone().isBlank()) {
            messages.add("phone", "Phone number is required.");
        } else if (!s.phone().matches("[0-9\\-\\.\\(\\)\\+ ]+")) {
            messages.add("phone", "Phone number contains invalid characters.");
        }

        if ( messages.isEmpty() ) {
            return new Result.Pass(new SupplierData.Validated(s.companyName(), s.contactName(), s.contactTitle(), s.phone()));
        } else {
            return new Result.Fail(messages);
        }
    }
}
