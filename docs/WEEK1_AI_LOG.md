# Week 1: AI Log (Debugging & Testing)

| Entry | Issue / Error Encountered | AI-Assisted Debugging & Resolution | Testing / Verification |
| :--- | :--- | :--- | :--- |
| **1. GitHub Repository Error** | ERROR: Repository not found. fatal: Could not read from remote repository. when running git push -u origin main after setting up SSH. | AI identified that while SSH authentication succeeded, the remote repository car-rental-api had not yet been created on GitHub. Guided creating an empty repository (without README/.gitignore/License) matching the exact remote name car-rental-api. | Re-ran git push -u origin main and verified on GitHub that the main branch and initial commit (e89c0aa) appeared. |
| **2. SSH DNS Resolution Error** | ssh: Could not resolve hostname github.com: Name or service not known during git push. | AI diagnosed it as a temporary local network/DNS resolution issue rather than an SSH key or Git error. Suggested flushing DNS (ipconfig /flushdns) or retrying after the network stabilized. | Retried git push and confirmed successful remote synchronization with all 5 commits (e89c0aa to 4d3990) visible in the GitHub commit history. |
