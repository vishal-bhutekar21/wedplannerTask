# 💍 Wedding Planner App

A comprehensive Android application designed to help couples plan their perfect wedding day. Built with modern Android development practices and Material Design 3.

## 📱 Features

### Core Modules
- **🎉 Splash Screen**: Animated wedding rings icon with modern gradient background
- **🔐 Authentication**: Secure login/signup with email validation and password hashing
- **✅ Wedding Checklist**: Complete task management with CRUD operations, filtering, and swipe-to-delete
- **🏛️ Venue Listings**: Browse 10+ sample venues with filtering by price and capacity
- **💰 Budget Calculator**: Interactive budget tracking with 6 categories and real-time calculations
- **👥 Guest Management**: RSVP tracking, guest summary, and invitation management
- **🤝 Vendor Management**: Full CRUD operations for wedding service providers
- **📅 Timeline/Schedule**: Wedding day planning with event scheduling
- **📸 Photo Gallery**: Wedding photo and inspiration image management

### Modern UI Features
- **🎨 Vibrant Color Scheme**: 
  - Primary: #4CAF50 (vibrant green)
  - Secondary: #FF7043 (coral orange) 
  - Accent: #FFC107 (amber yellow)
- **🌙 Dark Theme**: Complete night mode support with adaptive colors
- **📱 Modern Toolbar**: Professional menu with Profile, Timeline, Settings, and Logout
- **🎯 Material Design 3**: Latest design components and patterns
- **🔄 Smooth Animations**: Fade-in, slide-up, and transition animations
- **📐 Responsive Layout**: Constraint-based layouts that work on all screen sizes

## 🛠️ Technical Stack

### Architecture
- **Pattern**: MVVM (Model-View-ViewModel)
- **Database**: SQLite with custom DBHelper
- **UI Framework**: Material Design 3
- **Navigation**: Fragment-based with BottomNavigationView

### Dependencies
```gradle
- Material Design Components
- RecyclerView
- ConstraintLayout
- CardView
- ViewPager2
- Navigation Components
```

### Requirements
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 36 (Android 14)
- **Language**: Java
- **Build System**: Gradle with Kotlin DSL

## 📁 Project Structure

```
app/
├── src/main/java/com/example/task01/
│   ├── activities/          # Login, Signup, Splash, Main activities
│   ├── fragments/           # Core app fragments (Dashboard, Venues, Budget, etc.)
│   ├── adapters/           # RecyclerView adapters for lists
│   ├── models/             # Data models (User, Venue, Task, etc.)
│   ├── database/           # SQLite database helper
│   └── utils/              # Utility classes and constants
├── src/main/res/
│   ├── layout/             # XML layout files
│   ├── drawable/           # Vector drawables and gradients
│   ├── values/             # Colors, strings, themes
│   ├── values-night/       # Dark theme resources
│   └── menu/               # Navigation and toolbar menus
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- JDK 8 or higher
- Android SDK 26+

### Installation
1. Clone the repository:
```bash
git clone https://github.com/vishal-bhutekar21/wedplannerTask.git
```

2. Open the project in Android Studio

3. Sync the project with Gradle files

4. Run the app on an emulator or physical device

### First Run
1. The app will show a beautiful splash screen with animated wedding rings
2. Create a new account or login with existing credentials
3. Explore the dashboard with quick actions and recent activity
4. Navigate through different sections using the bottom navigation

## 📋 App Sections

### 🏠 Dashboard
- Welcome message with wedding countdown
- Budget progress overview
- Quick action buttons
- Recent activity feed

### ✅ Checklist
- Add, edit, and delete wedding tasks
- Filter tasks by status and priority
- Swipe-to-delete functionality
- Progress tracking

### 🏛️ Venues
- Browse wedding venues with beautiful gradient images
- Modern chip-based filtering system
- Filter by price range and guest capacity
- Collapsible filter panel for clean UI

### 💰 Budget
- Professional budget tracking interface
- Visual progress indicators
- Category-wise expense breakdown
- Budget tips and recommendations

### 👥 Guests
- Manage wedding guest list
- RSVP tracking
- Guest categories (Family, Friends, Colleagues)
- Contact integration

### 🤝 Vendors
- Vendor management system
- Contact information storage
- Service category organization
- Quick communication options

## 🎨 Design Highlights

### Color Palette
- **Primary Green**: #4CAF50 - Fresh and vibrant
- **Coral Orange**: #FF7043 - Warm and inviting
- **Amber Yellow**: #FFC107 - Elegant accent
- **Night Theme**: Adaptive colors for dark mode

### UI Components
- **Rounded Cards**: 16dp corner radius for modern look
- **Elevated Surfaces**: Subtle shadows and depth
- **Typography**: Clean sans-serif fonts with proper spacing
- **Icons**: Material Design icons with custom wedding-themed graphics

## 🔧 Key Features Implementation

### Modern Filter System
- Chip-based filtering for better UX
- Collapsible panels to save space
- Real-time filter application
- Clear visual feedback

### Professional Toolbar
- Replaced FAB with clean toolbar menu
- Profile, Timeline, Settings, and Logout options
- Proper menu handling with confirmation dialogs

### Database Integration
- SQLite with custom DBHelper
- Sample data for demonstration
- CRUD operations for all entities
- Efficient data management

## 🐛 Resolved Issues

- ✅ Fixed adaptive icon compatibility (minSdk 26)
- ✅ Created all missing layout files
- ✅ Fixed lambda expression effectively final variables
- ✅ Added proper imports and dependencies
- ✅ Updated color resources for theme support
- ✅ Fixed XML parsing errors in layouts
- ✅ Resolved build compilation issues

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Developer

**Vishal Bhutekar**
- GitHub: [@vishal-bhutekar21](https://github.com/vishal-bhutekar21)
- Project Link: [Wedding Planner Task](https://github.com/vishal-bhutekar21/wedplannerTask)

## 📱 Screenshots

*Screenshots will be added soon showing the beautiful UI and modern design*

## 🔮 Future Enhancements

- [ ] Photo gallery with image upload
- [ ] Wedding website generator
- [ ] Seating chart planner with drag-and-drop
- [ ] Registry/Gift tracker
- [ ] Weather forecast integration
- [ ] Expense tracking with receipt scanning
- [ ] Real-time collaboration features
- [ ] Push notifications for reminders

## 📞 Support

If you encounter any issues or have questions, please open an issue on GitHub or contact the developer.

---

*Made with ❤️ for couples planning their special day*
