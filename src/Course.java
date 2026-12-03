public class Course implements Methods {
    private String name;
    private int totalClasses;
    private int attendedClasses;
    private double tutorial1;
    private double tutorial2;

    public Course(String name, int totalClasses, int attendedClasses, double tutorial1, double tutorial2) {
        this.name = name;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
        this.tutorial1 = tutorial1;
        this.tutorial2 = tutorial2;
    }

    
    public String getName() {
        return name;
    }

    public double getAttendance() {
        return (attendedClasses * 100.0) / totalClasses;
    }

    public double getAverageTutorialMark() {
        return (tutorial1 + tutorial2) / 2.0;
    }

    public String getRiskStatus() {
        double avgMark = getAverageTutorialMark();
        if (getAttendance() < 60.0 && avgMark < 6.0) {
            return "CRITICAL RISK";
        } else if (getAttendance() < 60.0) {
            return "HIGH RISK (Low Attendance)";
        } else if (avgMark < 6.0) {
            return "MODERATE RISK (Low Tutorial Marks)";
        } else {
            return "SAFE";
        }
    }

    public void getInfo() {
        System.out.printf("%s | Attendance: %.1f%% | Tutorial Mark (Avg): %.1f/10 | Status: %s%n",
                name, getAttendance(), getAverageTutorialMark(), getRiskStatus());
    }

    public String getReportLine() {
        return String.format("%s | Attendance: %.1f%% | Tutorial Mark (Avg): %.1f/10 | Status: %s",
                name, getAttendance(), getAverageTutorialMark(), getRiskStatus());
    }
}

interface Methods {
    public String getName();
    public double getAttendance();
    public double getAverageTutorialMark();
    public String getRiskStatus();
}