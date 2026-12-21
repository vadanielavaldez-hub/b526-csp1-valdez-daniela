vadanielavaldez-hub
b526-csp1-valdez-daniela
Repository navigation
Code
Issues
Pull requests
Agents
Actions
Projects
Wiki
Security and quality
Insights
Settings
vadanielavaldez-hub
b526-csp1-valdez-daniela
Public
Go to file
t
T
vadanielavaldez-hub
vadanielavaldez-hub
Add studio_db.sql schema
51fd5dc
 · 
16 minutes ago
Name		
.idea
Add Session 3 Playlist entity, repository, service, CLI view, and das…
yesterday
src/main/java/com/joysistvi/recordingapp
Connect to studio_db and verify auth and catalog flows
1 hour ago
.gitignore
put the RecordingStudioApplication
2 days ago
README.md
Initialize README with project details and features
38 minutes ago
pom.xml
put the RecordingStudioApplication
2 days ago
studio_db.sql
Add studio_db.sql schema
16 minutes ago
Repository files navigation
README
RecordingStudioConsoleApp
A Java console application for managing a recording studio's catalog of artists, albums, songs, users, and playlists. Built with JDBC and MySQL using a clean 3-tier architecture, and built as my final project for the Programming (Java) NC III course.

Table of Contents
Features
Tech Stack
Architecture
Project Structure
Database Design
Use Cases
Getting Started
Running the App
Sample Usage
Design Decisions
Troubleshooting
Author
Acknowledgements
Features
Full CRUD for Artists, Albums, Songs, and Playlists
One playlist per user (1:1 relationship, enforced by a UNIQUE constraint on playlists.user_id)
Soft delete (archive / restore) for Songs, so data is never lost by accident
Search by keyword (Songs, Artists, Albums)
Login and registration with BCrypt password hashing
Role-based access control:
USER: browse the catalog, search songs, and manage their own playlist
ADMIN: everything a user can do, plus manage Artists, Albums, Songs, and Users
Many-to-many playlists: add and remove songs in a playlist
User-friendly console UX:
Descriptive error messages
Press Enter to keep the current value when updating
Y/N confirmation before destructive actions
The list is re-displayed after every create, update, or delete
SQL injection safe: every query uses PreparedStatement
Tech Stack
Area	Technology
Language	Java 17
Database	MySQL 8.x
Data access	JDBC (PreparedStatement, try-with-resources)
Build tool	Maven
Password hashing	jBCrypt (org.mindrot:jbcrypt)
IDE (recommended)	IntelliJ IDEA
Architecture
┌──────────────────────┐
│  Presentation Tier   │   Views: Scanner input, System.out output
└──────────┬───────────┘
           │ calls
┌──────────▼───────────┐
│     Service Tier     │   Business logic and validation
└──────────┬───────────┘
           │ calls
┌──────────▼───────────┐
│  Data Access Tier    │   Repositories: JDBC and SQL only
└──────────┬───────────┘
           │
        ┌──▼──┐
        │MySQL│
        └─────┘
About

No description, website, or topics provided.
Resources
Readme
Activity
Stars
0 stars
Watchers
0 watching
Forks
0 forks
Releases
No releases published
Create a new release
Packages
No packages published
Publish your first package
Contributors
1
 (1)
@vadanielavaldez-hub
vadanielavaldez-hub
Languages
Java
100%
