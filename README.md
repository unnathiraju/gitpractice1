Git Configuration

1. Setup Git by following the below steps.

2. Generate a new SSH key (if needed) - Using cmd

ssh-keygen -t ed25519 -C "unnathiraju2508@gmail.com"

Press Enter to accept the default location:

Plain Text
~/.ssh/id_ed25519

Optionally set a passphrase.

3. Start the SSH agent

Git Bash (Windows):

eval "$(ssh-agent -s)"
ssh-add ~/.ssh/id_ed25519

4. Copy the public key - Copy key to the file

cat ~/.ssh/id_ed25519.pub

Copy the entire output, which looks like:

Plain Text
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAI... your-email@example.com

5. Add the key to GitHub
Go to GitHub → Settings → SSH and GPG keys
Click New SSH key
Give it a title (e.g., "My Laptop")
Paste the public key
Click Add SSH key

6. Test the connection
Shell
ssh -T git@github.com

Expected result:

Plain Text
Hi unnathiraju! You've successfully authenticated, but GitHub does not provide shell access.

7. Clone the repository

git clone git@github.com:unnathiraju/gitpractice1.git


Git Commit

1. Sync the Repo and Stage the changes.
2. Commit the Changes
3. Push the changes

https://github.com/unnathiraju/gitpractice1/pull/1/changes

git cherry-pick 53033ed369c15fd5f45a480cdf7e1f106cde0cbf

git revert a2a357bb9dc818318f3378abc6203a13ad97edcb     

git rebase

