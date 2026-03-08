import java.sql.Blob;
import java.util.ArrayList;
import java.util.List;

class ResumeDetails {
    int id;
    String name;
    String phoneNumber;
    String age;
    String dob;
    String email;
    String address;
    String objective;
    String linkedIn;
    String sslcMark;
    String sslcInstitution;
    String sslcYear;
    String hscMark;
    String hscInstitution;
    String hscYear;
    String degreeCount;
    String jobCount;
    String techSkills;
    String softSkills;
    String certifications;
    String projects;
    String volunteerExperience;
    String languagesSpoken;
    String hobbies;
    String publications;
    byte[] profileImage;
    String fileName;

    List<EducationDetails> educationList = new ArrayList<>();
    List<WorkDetails> workList = new ArrayList<>();

    // Constructor
    public ResumeDetails(int id, String name, String phoneNumber, String age, String dob,
                         String email, String address, String objective, String linkedIn,
                         String sslcMark, String sslcInstitution, String sslcYear,
                         String hscMark, String hscInstitution, String hscYear,
                         String degreeCount, String jobCount, String techSkills,
                         String softSkills, String certifications, String projects,
                         String volunteerExperience, String languagesSpoken,
                         String hobbies, String publications, byte[] profileImage, String file) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.dob = dob;
        this.email = email;
        this.address = address;
        this.objective = objective;
        this.linkedIn = linkedIn;
        this.sslcMark = sslcMark;
        this.sslcInstitution = sslcInstitution;
        this.sslcYear = sslcYear;
        this.hscMark = hscMark;
        this.hscInstitution = hscInstitution;
        this.hscYear = hscYear;
        this.degreeCount = degreeCount;
        this.jobCount = jobCount;
        this.techSkills = techSkills;
        this.softSkills = softSkills;
        this.certifications = certifications;
        this.projects = projects;
        this.volunteerExperience = volunteerExperience;
        this.languagesSpoken = languagesSpoken;
        this.hobbies = hobbies;
        this.publications = publications;
        this.profileImage = profileImage;
        this.fileName = file;
    }
}
