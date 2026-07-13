public class SmartLibraryMembershipSystem {
    static class LibraryMember {
        protected final String memberName;
        protected final String memberId;

        LibraryMember(String memberName, String memberId) {
            this.memberName = memberName;
            this.memberId = memberId;
        }

        public double calculateFine(int overdueDays) {
            return overdueDays * 5.0;
        }

        public void printMemberDetails() {
            System.out.println("Member Name: " + memberName);
            System.out.println("Member ID: " + memberId);
        }
    }

    static class StudentMember extends LibraryMember {
        StudentMember(String memberName, String memberId) {
            super(memberName, memberId);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 2.0;
        }
    }

    static class FacultyMember extends LibraryMember {
        FacultyMember(String memberName, String memberId) {
            super(memberName, memberId);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 1.0;
        }
    }

    static class GuestMember extends LibraryMember {
        GuestMember(String memberName, String memberId) {
            super(memberName, memberId);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 8.0;
        }
    }

    public static void main(String[] args) {
        LibraryMember[] members = {
                new StudentMember("Aarav", "ST101"),
                new FacultyMember("Dr. Sen", "FC202"),
                new GuestMember("Maya", "GS303")
        };

        int overdueDays = 4;
        String searchId = "FC202";

        for (LibraryMember member : members) {
            member.printMemberDetails();
            System.out.println("Fine for " + overdueDays + " overdue days: " + member.calculateFine(overdueDays));
            System.out.println();
        }

        for (LibraryMember member : members) {
            if (member.memberId.equals(searchId)) {
                System.out.println("Matched member: " + member.memberName + " (" + member.memberId + ")");
                break;
            }
        }
    }
}