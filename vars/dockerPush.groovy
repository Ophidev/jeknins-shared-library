def call(Map args = [:]) {

    def imageName = args.imageName ?: error("Image name is required")
    def imageTag = args.imageTag ?: "latest"
    def credentials = args.credentials ?: "docker-hub-credentials"

    echo "Pushing Docker image: ${imageName}:${imageTag}"

    withCredentials([
        usernamePassword(
            credentialsId: credentials,
            usernameVariable: "DOCKER_USERNAME",
            passwordVariable: "DOCKER_PASSWORD"
        )
    ]) {

        sh """
            echo "\$DOCKER_PASSWORD" | docker login -u "\$DOCKER_USERNAME" --password-stdin

            docker tag ${imageName}:${imageTag} docker.io/\$DOCKER_USERNAME/${imageName}:${imageTag}

            docker push docker.io/\$DOCKER_USERNAME/${imageName}:${imageTag}
        """
    }
}