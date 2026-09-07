📘 Assignment - 02

Topics Covered: User Authentication, User Authorization, Google SSO

🎯 Objective

The goal of this assignment is to:

Create different Jenkins jobs for Developer, Testing, and DevOps teams.

Implement Role-Based Access Control (RBAC) so each team has access only to their jobs.

Enable Single Sign-On (SSO) with Google for Jenkins login.

🏗️ Part 1 – Jenkins RBAC Setup

🔹 Step 1: Create Dummy Jobs

Developer Jobs → dev-1, dev-2, dev-3

Testing Jobs → test-1, test-2, test-3

DevOps Jobs → devops-1, devops-2, devops-3

<img width="1406" height="652" alt="image" src="https://github.com/user-attachments/assets/0de07aea-3a6c-4f4b-9981-d626c221ed59" />


Each job has a simple shell step:

![alt text](./images/image-2.png)

🔹 Step 2: Create Views

![alt text](./images/image-3.png)

![alt text](./images/image-4.png)

![alt text](./images/image-5.png)

🔹 Step 3: Install & Enable Role Strategy Plugin

Manage Jenkins → Plugins → Install Role-based Authorization Strategy

Manage Jenkins → Configure Global Security → Select Role-Based Strategy


🔹 Step 4: Create Roles

dev-owners → ^dev-.* → Read, Discover, Build, Configure, Workspace

test-owners → ^test-.* → same perms for test-*

devops-owners → ^devops-.* → same perms for devops-*

test-view → ^test-.* → Read only

dev-view → ^dev-.* → Read only

<img width="1015" height="352" alt="image" src="https://github.com/user-attachments/assets/e584ff78-87f8-4606-a073-a605e06403f7" />


🔹 Step 5: Assign Roles

Developer team → Full control on dev-*

Testing team → Full control on test-* + Read-only dev-*

DevOps team → Full control on devops-* + Read-only dev-* + Read-only test-*

Admin  → Full access

![alt text](./images/image-8.png)

🚀 Part 2 – Enable Google SSO in Jenkins

🔹 Step 1: Create OAuth Credentials in Google Cloud Console

Go to Google Cloud Console → APIs & Services → Credentials

Create OAuth Client ID → Type = Web Application

Add Authorized Redirect URI:


for my case :

Example: http://localhost:8080/securityRealm/finishLogin

🔹 Step 2: Configure Jenkins for OIDC

Manage Jenkins → Configure Global Security → OpenID Connect

Well-Known Config URL →

https://accounts.google.com/.well-known/openid-configuration

Client ID → (from Google)

Client Secret → (from Google)

Scopes → openid profile email

User name field → email

Full name field → name

Email field → email

✅ Enable Escape Hatch → Username: Raushan, Password: <your-password>

![alt text](./images/image-9.png)

![alt text](./images/image-10.png)

![alt text](./images/image-11.png)

🔹 Step 3: Login with Google

Logout of Jenkins → Click Login with OpenID Connect

Select your Gmail (your-email@gmail.com)

Jenkins will log you in with your Google account


✅ Final Outcome

Developers see only their jobs.

![alt text](./images/image-12.png)

Testers see their jobs + read-only Dev jobs.

![alt text](./images/image-13.png)

DevOps see their jobs + read-only Dev + Test jobs.

Admin (Raushan) has full access.

![alt text](./images/image-14.png)

Jenkins supports Google SSO login + local login fallback.

👩‍💻 Author

Raushan
