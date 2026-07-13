public class CourseHierarchy {
    static class Course {
        protected final String courseName;
        protected final int duration;

        Course(String courseName, int duration) {
            this.courseName = courseName;
            this.duration = duration;
        }

        public void displayCourseDetails() {
            System.out.println("Course Name: " + courseName);
            System.out.println("Duration: " + duration + " weeks");
        }
    }

    static class OnlineCourse extends Course {
        private final String platform;
        private final boolean isRecorded;

        OnlineCourse(String courseName, int duration, String platform, boolean isRecorded) {
            super(courseName, duration);
            this.platform = platform;
            this.isRecorded = isRecorded;
        }

        @Override
        public void displayCourseDetails() {
            super.displayCourseDetails();
            System.out.println("Platform: " + platform);
            System.out.println("Recorded Sessions: " + isRecorded);
        }
    }

    static class PaidOnlineCourse extends OnlineCourse {
        private final double fee;
        private final double discount;

        PaidOnlineCourse(String courseName, int duration, String platform, boolean isRecorded, double fee, double discount) {
            super(courseName, duration, platform, isRecorded);
            this.fee = fee;
            this.discount = discount;
        }

        public double getNetFee() {
            return fee - discount;
        }

        @Override
        public void displayCourseDetails() {
            super.displayCourseDetails();
            System.out.println("Fee: " + fee);
            System.out.println("Discount: " + discount);
            System.out.println("Net Fee: " + getNetFee());
        }
    }

    public static void main(String[] args) {
        PaidOnlineCourse paidOnlineCourse = new PaidOnlineCourse("Java Masterclass", 8, "Udemy", true, 4999.0, 1000.0);
        paidOnlineCourse.displayCourseDetails();
    }
}