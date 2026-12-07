terraform {
  required_providers {
    docker = {
      source = "kreuzwerker/docker"
    }
  }
}

provider "docker" {
  host = "unix:///Users/ashvc/.docker/run/docker.sock"
}

resource "docker_container" "personal_task_manager" {
  name = "personal-task-manager-terraform"
  image = "personal-task-manager:latest"
  memory = 512
  memory_swap = 1024

  ports {
    internal = 8080
    external = 8081
  }
}