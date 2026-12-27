package com.spring26.section2.group13.movieproductionhouse;

import com.spring26.section2.group13.movieproductionhouse.alif.Complaint;
import com.spring26.section2.group13.movieproductionhouse.alif.ComplianceTask;
import com.spring26.section2.group13.movieproductionhouse.alif.Movie;
import com.spring26.section2.group13.movieproductionhouse.alif.Subscriber;
import com.spring26.section2.group13.movieproductionhouse.helpers.BinaryFileHelper;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;

public class DummyDataGenerator {

    public static void main(String[] args) {
        File directory = new File("data");
        if (!directory.exists()) {
            directory.mkdir();
        }

        addMovies();
        addSubscribers();
        addComplaints();
        addComplianceTasks();

        System.out.println("Dummy data generated successfully!");
    }

    public static void addMovies() {
        ArrayList<Movie> movieList = new ArrayList<>();

        movieList.add(new Movie("Demo English Action 01", "Action", "English", 116, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo English Sci-Fi 01", "Sci-Fi", "English", 126, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo English Action 02", "Action", "English", 108, "PG-13", "Pending", "Flagged for Violence"));
        movieList.add(new Movie("Demo English Family 01", "Family", "English", 96, "G", "Approved", "None"));

        movieList.add(new Movie("Demo Bengali Action 01", "Action", "Bengali", 105, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo Bengali Drama 01", "Drama", "Bengali", 111, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo Bengali Drama 02", "Drama", "Bengali", 95, "G", "Approved", "None"));

        movieList.add(new Movie("Demo Hindi Comedy 01", "Comedy", "Hindi", 110, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo Hindi Action 01", "Action", "Hindi", 124, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo Hindi Comedy 02", "Comedy", "Hindi", 102, "PG-13", "Approved", "None"));

        movieList.add(new Movie("Demo Spanish Sci-Fi 01", "Sci-Fi", "Spanish", 94, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo Spanish Family 01", "Family", "Spanish", 105, "PG", "Approved", "None"));

        movieList.add(new Movie("Demo English Horror 01", "Horror", "English", 112, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo English Horror 02", "Horror", "English", 90, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo English Action 03", "Action", "English", 140, "PG", "Approved", "None"));
        movieList.add(new Movie("Demo English Comedy 01", "Comedy", "English", 113, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo English Sci-Fi 02", "Sci-Fi", "English", 119, "PG-13", "Approved", "None"));
        movieList.add(new Movie("Demo English Family 02", "Family", "English", 104, "PG", "Approved", "None"));

        File movieFile = new File("data/movies.bin");
        BinaryFileHelper.writeAllObjects(movieFile, movieList);
    }

    public static void addSubscribers() {
        ArrayList<Subscriber> subscriberList = new ArrayList<>();

        subscriberList.add(new Subscriber("Demo Subscriber One", "demo-viewer-1@example.test", "DemoOnly-Viewer-One!",
                LocalDate.of(1990, 1, 15), "Action", 50.0, "Premium"));
        subscriberList.add(new Subscriber("Demo Subscriber Two", "demo-viewer-2@example.test", "DemoOnly-Viewer-Two!",
                LocalDate.of(1992, 6, 10), "Sci-Fi", 0.0, "Free"));

        File subscriberFile = new File("data/subscribers.bin");
        BinaryFileHelper.writeAllObjects(subscriberFile, subscriberList);
    }

    public static void addComplaints() {
        ArrayList<Complaint> complaintList = new ArrayList<>();

        complaintList.add(new Complaint("DEMO-C-001", "Playback Issue",
                "The audio is out of sync on Demo English Sci-Fi 01.", "Pending"));
        complaintList.add(new Complaint("DEMO-C-002", "Billing Issue",
                "The sample subscription was recorded twice.", "Reviewed"));

        File complaintFile = new File("data/complaints.bin");
        BinaryFileHelper.writeAllObjects(complaintFile, complaintList);
    }

    public static void addComplianceTasks() {
        ArrayList<ComplianceTask> taskList = new ArrayList<>();

        taskList.add(new ComplianceTask("DEMO-T-001", "Demo English Action 02", "Assign Age Rating", "Pending"));
        taskList.add(new ComplianceTask("DEMO-T-002", "Demo English Sci-Fi 02", "Review Flagged Content", "In Progress"));

        File taskFile = new File("data/complianceTasks.bin");
        BinaryFileHelper.writeAllObjects(taskFile, taskList);
    }
}