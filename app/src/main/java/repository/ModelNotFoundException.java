package repository;

import model.Model;

public class ModelNotFoundException extends Exception {
    public final Class<? extends Model> modelClass;

    public ModelNotFoundException(Class<? extends Model> modelClass, String message) {
        super(message);

        this.modelClass = modelClass;
    }

    public ModelNotFoundException(Class<? extends Model> modelClass) {
        this(modelClass, modelClass.getSimpleName() + " is not found.");
    }
}
