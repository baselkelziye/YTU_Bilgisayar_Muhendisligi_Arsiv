#!/bin/bash


# 1️⃣ Variables
BACKUP_DIR="/home/user/backups"
LOG_FILE="/home/user/backup_log.txt"
DATE=$(date +"%Y-%m-%d %H:%M:%S")

# 2️⃣ Bash commands
echo "Backup check started at $DATE"
echo "Checking backup directory: $BACKUP_DIR"

# If backup directory doesn’t exist, create it
if [ ! -d "$BACKUP_DIR" ]; then
    echo "Backup directory not found. Creating it now..."
    mkdir -p "$BACKUP_DIR"
    echo "Directory created."
else
    echo "Backup directory exists."
fi

# 3️⃣ Loops
# Loop through all .txt files in the current directory
echo "Copying text files to backup folder..."
for FILE in *.txt; do
    # 4️⃣ Conditionals inside the loop
    if [ -f "$FILE" ]; then
        cp "$FILE" "$BACKUP_DIR"
        echo "Copied: $FILE"
    else
        echo "No text files found to copy."
        break
    fi
done

# Log the completion
echo "Backup completed on $DATE" >> "$LOG_FILE"
echo "Log updated: $LOG_FILE"
