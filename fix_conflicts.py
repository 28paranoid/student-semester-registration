import os
import sys

files = [
    r"settings.gradle.kts",
    r"gradlew.bat",
    r"gradlew",
    r"gradle.properties",
    r"gradle\wrapper\gradle-wrapper.properties",
    r"build.gradle.kts",
    r"app\src\main\res\values\themes.xml",
    r"app\src\main\res\values\strings.xml",
    r"app\src\main\AndroidManifest.xml",
    r"app\build.gradle.kts"
]

for file in files:
    if not os.path.exists(file): continue
    with open(file, 'r', encoding='utf-8') as f:
        lines = f.readlines()
    
    out_lines = []
    state = 'NORMAL'
    for line in lines:
        if line.startswith('<<<<<<< HEAD'):
            state = 'IN_HEAD'
        elif line.startswith('======='):
            state = 'IN_OTHER'
        elif line.startswith('>>>>>>>'):
            state = 'NORMAL'
        else:
            if state == 'NORMAL' or state == 'IN_HEAD':
                out_lines.append(line)
                
    with open(file, 'w', encoding='utf-8') as f:
        f.writelines(out_lines)
