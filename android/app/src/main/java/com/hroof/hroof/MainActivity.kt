#!/usr/bin/env bash
set -euo pipefail

PROJECT_DIR="${1:-.}"
cd "$PROJECT_DIR"

# 1. حذف ملفات ومجلدات React Native / Expo وبقايا البناء
rm -rf \
  app.json \
  App.tsx \
  babel.config.js \
  index.js \
  metro.config.js \
  package.json \
  react-native.config.js \
  tsconfig.json \
  node_modules \
  build \
  app/build \
  .gradle

# 2. إنشاء مسار الحزمة الموحدة com.hroof.hroof
TARGET_PKG_DIR="app/src/main/java/com/hroof/hroof"
mkdir -p "$TARGET_PKG_DIR"

# 3. إزالة MainActivity.kt لتجنب تعارض النشاط الرئيسي مع MainActivity.java
rm -f "$TARGET_PKG_DIR/MainActivity.kt"

# 4. نقل MainActivity.java إن كان موجوداً في الجذر أو مسار آخر
if [ -f "MainActivity.java" ]; then
  mv -f "MainActivity.java" "$TARGET_PKG_DIR/MainActivity.java"
elif [ -f "app/src/main/java/com/hrof/hrof/MainActivity.java" ]; then
  mv -f "app/src/main/java/com/hrof/hrof/MainActivity.java" "$TARGET_PKG_DIR/MainActivity.java"
fi

echo "✅ تم تنظيف الهيكل وتجهيز المسار: $TARGET_PKG_DIR/MainActivity.java"
