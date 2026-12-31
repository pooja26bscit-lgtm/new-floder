# Workspace Rules

## Auto-Commit and Push After Every Prompt

After completing any changes for a user prompt in this repository:
1. Ensure the Git remote `origin` points to `https://github.com/pooja26bscit-lgtm/new-floder.git` and the active branch is `main`.
2. Stage the relevant changes (`git add`), commit them with a clear commit message (`git commit -m "..."`), and push to `origin main` (`git push -u origin main`).
3. If the `commit-progression-changelog-builder` workflow is applicable and used, ensure both the primary commit and the `CHANGELOG.md` progression commit are pushed to `origin main`.
