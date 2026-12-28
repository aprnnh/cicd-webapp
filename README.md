# CI/CD Pipeline for a Containerized Web Application

**Tools:** Git, GitHub, Jenkins, Maven, Docker, AWS EC2

## Flow
1. Code is pushed to GitHub.
2. Jenkins detects the change (Poll SCM, every 2 minutes).
3. Maven builds and tests the Java app.
4. Docker builds an image.
5. The container is deployed on AWS EC2 on port 80.
6. A health check confirms the app responds.

The pipeline is defined in the `Jenkinsfile`.

## Screenshots
![Jenkins](screenshots/jenkins.png)
![App](screenshots/app.png)
