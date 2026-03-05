public class Salesperson implements Comparable<Salesperson> {
    private String firstName, lastName;
    private int totalSales;

    public Salesperson(String first, String last, int sales) {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    public String toString() {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    public boolean equals(Object other) {
        if (!(other instanceof Salesperson))
            return false;
        Salesperson otherSalesperson = (Salesperson) other;
        return (lastName.equals(otherSalesperson.getLastName()) &&
                firstName.equals(otherSalesperson.getFirstName()));
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 31 * hash + (firstName != null ? firstName.hashCode() : 0);
        hash = 31 * hash + (lastName != null ? lastName.hashCode() : 0);
        return hash;
    }

    // Membandingkan berdasarkan total penjualan, jika sama menggunakan nama
    @Override
    public int compareTo(Salesperson otherSalesperson) {
        int result;

        if (this.totalSales < otherSalesperson.getSales()) {
            result = -1;
        } else if (this.totalSales > otherSalesperson.getSales()) {
            result = 1;
        } else {
            // Jika penjualan sama, bandingkan nama belakang
            result = this.lastName.compareTo(otherSalesperson.getLastName());
            // Jika nama belakang sama, bandingkan nama depan
            if (result == 0) {
                result = this.firstName.compareTo(otherSalesperson.getFirstName());
            }
        }
        return result;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getSales() {
        return totalSales;
    }
}