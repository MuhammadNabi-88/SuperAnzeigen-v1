# 🟢 SuperAnzeigen — Modern Online Marketplace

> **A modern alternative to Kleinanzeigen.**
> Buy, sell and discover items in your area — fast, secure and completely free.

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Render](https://img.shields.io/badge/Deployed_on-Render-46E3B7?style=for-the-badge&logo=render&logoColor=black)

### 🔗 Live Demo & Links

| | Link |
| --- | --- |
| **🌐 Live Website** | **https://superanzeigen.onrender.com** |
| **💻 Source Code** | https://github.com/YOUR-GITHUB-USERNAME/superanzeigen |
| **📄 Domain** | https://superanzeigen.de |

---

## 📌 What is SuperAnzeigen?

SuperAnzeigen is a full-stack marketplace inspired by **Kleinanzeigen / eBay Kleinanzeigen**, rebuilt with a modern, clean and mobile-friendly design.

Users can create an account, publish an ad in under 30 seconds with up to 10 photos, search and filter ads by category, price and city, and contact sellers directly.

The project was built from scratch — from database design to deployment — as a complete, production-ready web application.

---

## ✨ Key Features

### For Buyers
- 🔍 **Smart Search** — Search by title, description, city and ZIP
- 🎯 **Advanced Filters** — Filter by category, price range and condition
- 🖼️ **Multi-Image Gallery** — View up to 10 photos per ad with thumbnail navigation
- 📱 **Fully Responsive** — Works perfectly on mobile, tablet and desktop
- ❤️ **Favorites & Detail View** — Save and view ads in detail

### For Sellers
- 🚀 **Publish in 30 Seconds** — Create an ad with title, price, category, city, description and photos
- 📷 **Multi-Image Upload** — Upload up to 10 images per listing
- 🗂️ **My Ads Dashboard** — Manage your own listings
- 🗑️ **Delete Listings** — Full control over your ads

### For Admins
- 🛡️ **Moderation** — Admin can delete any listing
- 👤 **User Management** — Secure login / registration with session handling

---

## 🛠️ Tech Stack

| Layer | Technology |
| --- | --- |
| **Language** | Java 17 |
| **Backend** | Spring Boot 3.5, Spring MVC, Spring Data JPA |
| **Frontend** | Thymeleaf, HTML5, Plain CSS (No Framework) |
| **Database** | PostgreSQL (Production) / H2 (Local Development) |
| **Build Tool** | Maven |
| **Deployment** | Render.com + Custom Domain |
| **Version Control** | Git & GitHub |

**Why this stack?**
This is the exact stack used by many German companies for stable, maintainable enterprise web applications — no unnecessary complexity, clean code, easy to maintain.

---

## 🏗️ Project Architecture


superanzeigen/
├── src/main/java/com/superanzeigen/
│   ├── SuperanzeigenApplication.java   # Entry Point
│   ├── controller/                     # MVC Controllers
│   │   ├── HomeController.java         # Home & Search
│   │   ├── ListingController.java      # Create / Detail / Delete + Image Upload
│   │   └── AuthController.java         # Login / Register / Logout
│   ├── model/                          # JPA Entities
│   │   ├── Listing.java                # Ad + Image List
│   │   └── User.java                   # User
│   └── repository/                     # Spring Data JPA
│       ├── ListingRepository.java
│       └── UserRepository.java
├── src/main/resources/
│   ├── application.properties          # Config (DB, Port, Upload)
│   ├── static/css/style.css            # Modern, Responsive Plain CSS
│   └── templates/                      # Thymeleaf Views
│       ├── layout.html                 # Header / Footer / Logo
│       ├── home.html                   # Hero + Top Ads
│       ├── search.html                 # Search + Filter + Grid
│       ├── detail.html                 # Gallery + Seller Info
│       ├── create.html                 # Create Ad Form
│       ├── login.html                  # Login / Register
│       └── about.html
└── pom.xml                             # Maven Dependencies



**Design Principles:**
- Clean MVC separation — Controller, Model, View
- One responsibility per file — Easy to maintain and extend
- No business logic in templates

---

## 🗄️ Database Schema

**`listings`**
| Column | Type | Description |
| --- | --- | --- |
| id | BIGINT (PK) | Unique ad ID |
| title | VARCHAR | Ad title |
| price | DOUBLE | Price in € |
| category | VARCHAR | Auto, Immobilien, Elektronik, etc. |
| city | VARCHAR | City / Location |
| description | TEXT | Detailed description |
| condition | VARCHAR | Neu / Wie neu / Gebraucht |
| seller_name | VARCHAR | Seller name |
| seller_email | VARCHAR | Seller contact |
| is_featured | BOOLEAN | Top ad flag |
| is_active | BOOLEAN | Active / Deleted |
| created_at | TIMESTAMP | Creation date |

**`listing_images`** — One-to-Many, up to 10 images per listing
| Column | Type |
| --- | --- |
| listing_id | FK → listings.id |
| image_url | VARCHAR |

**`users`**
| Column | Type |
| --- | --- |
| id | BIGINT (PK) |
| name | VARCHAR |
| email | VARCHAR (Unique) |
| password | VARCHAR |

---

## 🚀 Run Locally

**Requirements:** Java 17 + Maven

```bash
# 1. Clone the project
git clone https://github.com/YOUR-GITHUB-USERNAME/superanzeigen.git
cd superanzeigen

# 2. Run the app
mvn spring-boot:run

# 3. Open in browser
http://localhost:8080


Email: demo@superanzeigen.de
Password: demo123

📸 Screenshots🏠 HomepageHomepage🔍 Search & FilterSearch📝 Create AdCreate Ad📱 Mobile ViewMobile


📈 What I Learned Building This

Building a complete MVC web app from scratch in Java / Spring Boot
Designing a clean, normalized database schema with relationships
Handling file uploads, validation and session-based authentication
Building a responsive UI with pure CSS — without a CSS framework
Deploying a Java application with a real PostgreSQL database and custom domain


🔮 Future Improvements

Real-time chat between buyer and seller
Password encryption with Spring Security + BCrypt
Image compression & Cloud Storage (AWS S3 / Supabase Storage)
Email verification & Password reset
Map view with location search

👨‍💻 AuthorYour Name

Full-Stack Developer | Java / Spring Boot
💻 GitHub: https://github.com/######
🌐 Portfolio: https://muhmmad-nabi-dev-wkl5.vercel.app/ 
