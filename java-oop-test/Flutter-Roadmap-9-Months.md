# 🗺️ Flutter Developer Roadmap (9 เดือน)

> **สร้างเมื่อ:** 28 มกราคม 2026  
> **ระดับปัจจุบัน:** Intermediate (ปานกลาง)  
> **เป้าหมาย:** พร้อมฝึกงานสาย Mobile Developer

---

## 📊 ผลการประเมินระดับปัจจุบัน

### สิ่งที่ทำได้แล้ว ✅

| หมวด             | รายละเอียด                                                                 |
| ---------------- | -------------------------------------------------------------------------- |
| **UI/Layout**    | Widget หลากหลาย (Container, Column, Row, Wrap, Stack, ListView)            |
| **Navigation**   | Navigator.push/pop, MaterialPageRoute, pushReplacement, pushAndRemoveUntil |
| **Firebase**     | Firebase Auth, Firestore CRUD, Firebase Options                            |
| **State**        | setState, StatefulWidget                                                   |
| **UX**           | Onboarding Screen, Loading Animation (Lottie), Form Validation             |
| **Architecture** | แยกไฟล์เป็น Screen ต่างๆ                                                   |
| **Packages**     | Lottie, Google Fonts, Font Awesome, Iconsax, Salomon Bottom Bar            |

### สิ่งที่ควรพัฒนา 🔶

| หมวด                 | รายละเอียด                       |
| -------------------- | -------------------------------- |
| **State Management** | ยังไม่ใช้ Provider/Bloc/Riverpod |
| **Architecture**     | ยังไม่แยก Logic ออกจาก UI        |
| **Testing**          | ยังไม่ได้เขียน Test              |
| **Error Handling**   | ยังไม่ครอบคลุม                   |

### คะแนนรวม

| เกณฑ์                | คะแนน               |
| -------------------- | ------------------- |
| UI/UX                | ⭐⭐⭐⭐ (4/5)      |
| Firebase Integration | ⭐⭐⭐⭐ (4/5)      |
| State Management     | ⭐⭐ (2/5)          |
| Architecture         | ⭐⭐⭐ (3/5)        |
| Testing              | ⭐ (1/5)            |
| **Overall**          | **⭐⭐⭐½ (3.5/5)** |

---

## 📅 Phase 1: Foundation Strengthening (เดือน 1-2)

### 🎯 เป้าหมาย: ปูพื้นฐานให้แน่น

### Dart Advanced

- [ ] Null Safety
- [ ] Async/Await, Future, Stream
- [ ] Extension Methods
- [ ] Generics

### Flutter Core Concepts

- [ ] Widget Lifecycle (initState, dispose, didUpdateWidget)
- [ ] Keys (ValueKey, GlobalKey)
- [ ] BuildContext ทำงานยังไง
- [ ] Inherited Widget

### 📚 แหล่งเรียน

- [dart.dev](https://dart.dev) (official)
- Flutter Widget of the Week (YouTube)

---

## 📅 Phase 2: State Management (เดือน 3-4)

### 🎯 เป้าหมาย: เชี่ยวชาญ State Management

### Week 1-2: Provider

- [ ] ChangeNotifier
- [ ] Consumer, Provider.of
- [ ] MultiProvider

### Week 3-4: Riverpod ⭐ (แนะนำ!)

- [ ] StateProvider
- [ ] FutureProvider, StreamProvider
- [ ] StateNotifierProvider

### Week 5-6: Bloc/Cubit (ถ้ามีเวลา)

- [ ] Cubit (ง่ายกว่า Bloc)
- [ ] BlocProvider, BlocBuilder
- [ ] Bloc Pattern

### 🔨 ลงมือทำ

- [ ] Refactor exam-practice ให้ใช้ Riverpod

---

## 📅 Phase 3: Architecture & Best Practices (เดือน 5-6)

### 🎯 เป้าหมาย: เขียนโค้ดแบบมืออาชีพ

### Clean Architecture

- [ ] Presentation Layer (UI)
- [ ] Domain Layer (Business Logic)
- [ ] Data Layer (API, Database)

### Design Patterns

- [ ] Repository Pattern
- [ ] Dependency Injection (get_it)
- [ ] Singleton Pattern

### API & Networking

- [ ] Dio (HTTP Client)
- [ ] Retrofit (Type-safe API)
- [ ] Error Handling
- [ ] Interceptors

### Local Storage

- [ ] SharedPreferences
- [ ] Hive / Isar
- [ ] SQLite (sqflite)

---

## 📅 Phase 4: Portfolio Project (เดือน 6-7)

### 🎯 เป้าหมาย: สร้างโปรเจกต์ใหม่ 1-2 ตัว

### 💡 ไอเดียโปรเจกต์

#### 1. 📱 E-Commerce App

- [ ] Product List + Detail
- [ ] Shopping Cart
- [ ] User Auth
- [ ] Order History

#### 2. 📝 Note/Task App

- [ ] CRUD Operations
- [ ] Local Database
- [ ] Search & Filter
- [ ] Reminder Notifications

#### 3. 🎬 Movie/Anime App

- [ ] Fetch from Public API
- [ ] Search
- [ ] Favorites
- [ ] Detail Page

### ⚡ โปรเจกต์ต้องมี

- [ ] Clean Architecture
- [ ] State Management (Riverpod/Bloc)
- [ ] Error Handling
- [ ] Loading States

---

## 📅 Phase 5: Testing & DevOps (เดือน 8)

### 🎯 เป้าหมาย: เขียน Test + Deploy ได้

### Testing

- [ ] Unit Test (test business logic)
- [ ] Widget Test (test UI)
- [ ] Integration Test
- [ ] Mockito (mock dependencies)

### CI/CD

- [ ] GitHub Actions
- [ ] Codemagic / Fastlane
- [ ] Auto build & deploy

### Publishing

- [ ] Google Play Store
- [ ] Firebase App Distribution
- [ ] App Signing

---

## 📅 Phase 6: Interview Prep (เดือน 9)

### 🎯 เป้าหมาย: พร้อมสัมภาษณ์!

### Technical Prep

- [ ] Flutter/Dart Interview Questions
- [ ] OOP Concepts
- [ ] Data Structures (List, Map, Set)
- [ ] Algorithm พื้นฐาน

### Portfolio Polish

- [ ] GitHub README ให้สวย
- [ ] Code Comments
- [ ] อัพแอปขึ้น Play Store
- [ ] เขียน Blog/Medium (optional)

### Soft Skills

- [ ] อธิบาย Project ได้
- [ ] ตอบได้ว่าทำไมเลือก Tech นี้
- [ ] บอกปัญหาที่เจอ + วิธีแก้

---

## 🛠️ Tools & Resources

| หมวด                | แนะนำ                                                   |
| ------------------- | ------------------------------------------------------- |
| **IDE**             | VS Code + Flutter Extension, Android Studio             |
| **Design**          | Figma, dribbble.com                                     |
| **API Testing**     | Postman, Thunder Client                                 |
| **Version Control** | Git + GitHub                                            |
| **Learn**           | Flutter Docs, Udemy, YouTube (Reso Coder, FilledStacks) |

---

## 📊 Weekly Schedule แนะนำ

### จันทร์-ศุกร์ (2-3 ชม./วัน)

- 1 ชม. เรียนทฤษฎี (ดู Video/อ่าน Docs)
- 1-2 ชม. ลงมือ Code

### เสาร์-อาทิตย์ (4-5 ชม./วัน)

- ทำ Project
- Review โค้ดตัวเอง
- ลองทำ Challenge เล็กๆ

---

## 🎯 Checkpoint ตรวจสอบตัวเอง

| เดือน | ควรทำได้                                                | สถานะ |
| ----- | ------------------------------------------------------- | ----- |
| 2     | อธิบาย Widget Lifecycle ได้, เขียน Async/Await คล่อง    | ⬜    |
| 4     | ใช้ Riverpod/Bloc ได้, Refactor โปรเจกต์เก่าเสร็จ       | ⬜    |
| 6     | เข้าใจ Clean Architecture, ใช้ Dio + Repository Pattern | ⬜    |
| 7     | มีโปรเจกต์ใหม่ 1 ตัวที่โชว์ได้                          | ⬜    |
| 8     | เขียน Unit Test ได้, อัพแอปขึ้น Play Store              | ⬜    |
| 9     | พร้อมสัมภาษณ์! 💪                                       | ⬜    |

---

## 📝 Notes

_เพิ่มบันทึกของคุณที่นี่..._

---

> 💡 **Tips:** เน้น Flutter ให้ลึกก่อน ดีกว่ารู้หลายอย่างแบบผิวเผิน!

---

_สร้างโดย GitHub Copilot_
