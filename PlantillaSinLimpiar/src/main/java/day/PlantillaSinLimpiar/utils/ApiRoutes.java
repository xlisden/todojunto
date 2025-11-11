package day.PlantillaSinLimpiar.utils;

public class ApiRoutes {

    public static class AlumnoRoutes {
        private AlumnoRoutes() {
            throw new UnsupportedOperationException();
        }

        public static final String BASE = "/api/alumnos";
        public static final String add = "/add";
        public static final String getById = "/{id}";
        public static final String edit = "/edit/{id}";
        public static final String delete = "/delete/{id}";
    }
}
