    import java.time.Year;

    public class Member{
    private String memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private int registrationYear;
    private String membershipType;

    private static int totalMembers = 0;

    public Member(String name, String email, String phoneNumber, int registrationYear, String membershipType) {
        totalMembers++;
        this.memberId = String.format("MBR%03d", totalMembers);
        setName(name);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setRegistrationYear(registrationYear);
        setMembershipType(membershipType);
    }

    public void displayInfo(){
        System.out.println("[" + memberId +"]"+ name);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("MemberShip: " + membershipType);
        System.out.println("Registration Year: " + registrationYear);
        System.out.println("Durasi Member: " + getMembershipDuration() + "tahun");
        System.out.println("Batas Pinjam: " +  getMaxBorrowLimit()+ "buku");
        System.out.println("Diskon Denda: " + (int)(getMembershipDiscount()*100)+"%");
    }

        public void upgradeMembership(String newType) {
            String[] rank = {"Silver", "Gold", "Platinum"};

            int curr = -1, next = -1;
            for (int i = 0; i < rank.length; i++) {
                if (rank[i].equalsIgnoreCase(membershipType)) curr = i;
                if (rank[i].equalsIgnoreCase(newType)) next = i;
            }

            if (curr == -1 || next == -1) {
                System.out.println("Error: Membership type tidak valid");
                return;
            }

            if (next <= curr) {
                System.out.println("Tidak bisa downgrade atau sama.");
                return;
            }
            this.membershipType = newType;
            System.out.println("Membership berhasil di-upgrade ke " + newType);
        }

        public int getMaxBorrowLimit() {
            switch (membershipType) {
                case "Platinum": return 10;
                case "Gold": return 7;
                default: return 5;
            }
        }

        public int getMembershipDuration() {
            return Year.now().getValue() - registrationYear;
        }

        public double getMembershipDiscount() {
            switch (membershipType) {
                case "Platinum": return 0.50;
                case "Gold": return 0.30;
                default: return 0.10;
            }
        }

        public static int getTotalMembers() {
            return totalMembers;
        }

        public void setName(String name) {
            if (name == null || name.isEmpty()) throw new IllegalArgumentException("Nama tidak boleh kosong");
            this.name = name;
        }

        public void setEmail(String email) {
            if (!email.contains("@") || !email.contains("."))
                throw new IllegalArgumentException("Email tidak valid");
            this.email = email;
        }

        public void setPhoneNumber(String phoneNumber) {
            if (!phoneNumber.matches("\\d{10,13}"))
                throw new IllegalArgumentException("Nomor telepon harus 10-13 digit");
            this.phoneNumber = phoneNumber;
        }

        public void setRegistrationYear(int year) {
            if (year < 2015 || year > 2025)
                throw new IllegalArgumentException("Tahun registrasi tidak valid");
            this.registrationYear = year;
        }

        public void setMembershipType(String type) {
            if (!type.equals("Silver") && !type.equals("Gold") && !type.equals("Platinum"))
                throw new IllegalArgumentException("Membership type harus Silver/Gold/Platinum");
            this.membershipType = type;
        }

        public String getMemberId() { return memberId; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getPhoneNumber() { return phoneNumber; }
        public int getRegistrationYear() { return registrationYear; }
        public String getMembershipType() { return membershipType; }
    }