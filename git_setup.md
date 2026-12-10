# Git Setup (PowerShell)

```powershell
# Initialize repo
git init

# Set global username and email
git config --global user.name "Your Name"
git config --global user.email "you@example.com"

# Set remote repo
git remote add origin https://github.com/USERNAME/REPO.git

# Fetch all
git fetch --all

# Create post_test from main (use master if your repo uses master)
git checkout -b post_test origin/main
# git checkout -b post_test origin/master
```
