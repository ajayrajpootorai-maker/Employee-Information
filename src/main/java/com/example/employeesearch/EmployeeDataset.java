package com.example.employeesearch;

import java.util.List;

/**
 * Sample employee dataset.
 */
public final class EmployeeDataset {

    private EmployeeDataset() {
    }

    public static List<Employee> load() {
        return List.of(
                new Employee("E001", "Alice Johnson", "Engineering", "Senior Software Engineer",
                        List.of("Java", "Spring Boot", "Microservices", "REST APIs", "Kafka")),
                new Employee("E002", "Brian Smith", "Engineering", "DevOps Engineer",
                        List.of("Docker", "Kubernetes", "Terraform", "CI/CD", "AWS")),
                new Employee("E003", "Carla Gomez", "Data Science", "Machine Learning Engineer",
                        List.of("Python", "PyTorch", "NLP", "Deep Learning", "MLOps")),
                new Employee("E004", "David Chen", "Data Science", "Data Analyst",
                        List.of("SQL", "Tableau", "Pandas", "Statistics", "Excel")),
                new Employee("E005", "Emma Wilson", "Human Resources", "HR Manager",
                        List.of("Recruitment", "Onboarding", "Employee Relations", "Payroll")),
                new Employee("E006", "Farhan Khan", "Finance", "Financial Analyst",
                        List.of("Accounting", "Financial Modeling", "Budgeting", "Excel", "SAP")),
                new Employee("E007", "Grace Lee", "Marketing", "Digital Marketing Specialist",
                        List.of("SEO", "Content Marketing", "Google Analytics", "Social Media")),
                new Employee("E008", "Henry Martinez", "Engineering", "Frontend Developer",
                        List.of("JavaScript", "React", "TypeScript", "CSS", "Accessibility")),
                new Employee("E009", "Isabella Rossi", "Design", "UX Designer",
                        List.of("Figma", "User Research", "Prototyping", "Wireframing")),
                new Employee("E010", "James O'Neill", "Sales", "Account Executive",
                        List.of("Negotiation", "CRM", "Lead Generation", "Client Relations")),
                new Employee("E011", "Kavita Sharma", "Engineering", "Backend Developer",
                        List.of("Python", "Django", "PostgreSQL", "Redis", "REST APIs")),
                new Employee("E012", "Liam Brown", "Information Technology", "IT Support Specialist",
                        List.of("Troubleshooting", "Networking", "Active Directory", "Help Desk")),
                new Employee("E013", "Mia Thompson", "Data Science", "Data Engineer",
                        List.of("Apache Spark", "Airflow", "ETL", "Scala", "Data Pipelines")),
                new Employee("E014", "Noah Williams", "Engineering", "QA Engineer",
                        List.of("Selenium", "Test Automation", "JUnit", "Cypress", "API Testing")),
                new Employee("E015", "Olivia Davis", "Finance", "Accountant",
                        List.of("Bookkeeping", "Tax Preparation", "Auditing", "QuickBooks")),
                new Employee("E016", "Priya Patel", "Engineering", "Mobile Developer",
                        List.of("Kotlin", "Android", "Jetpack Compose", "Firebase")),
                new Employee("E017", "Ryan Cooper", "Information Technology", "Security Engineer",
                        List.of("Penetration Testing", "SIEM", "Network Security", "Incident Response")),
                new Employee("E018", "Sofia Nguyen", "Marketing", "Brand Manager",
                        List.of("Brand Strategy", "Market Research", "Campaign Management", "Advertising")));
    }
}
