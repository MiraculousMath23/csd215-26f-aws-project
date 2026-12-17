package sales.feature.supplier.validation;

import sales.core.Supplier;

public interface SupplierData {

    record Unvalidated(String companyName, String contactName, String contactTitle, String phone) implements SupplierData {
        public static Unvalidated of(Supplier s) {
            return new Unvalidated(s.companyName(), s.contactName(), s.contactTitle(), s.phone());
        }
    }
    record Validated(
            String companyName,
            String contactName,
            String contactTitle,
            String phone
    ) implements SupplierData {
    }
}
