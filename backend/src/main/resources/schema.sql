DROP TABLE IF EXISTS BaseItem CASCADE;
DROP TABLE IF EXISTS BaseItem_Allergy CASCADE;
DROP TABLE IF EXISTS BaseItem_Dietary CASCADE;

CREATE TABLE BaseItem(
  id INT PRIMARY KEY,
  name VARCHAR(30),
  description VARCHAR(255),
  price DECIMAL(10, 2),
  imageURL VARCHAR(255),
  allergies VARCHAR(50),
  dietaries VARCHAR(50),
  category VARCHAR(30),
  CHECK (category IN ('STARTER', 'MAIN', 'SECONDARY', 'SIDE', 'DESSERT'))
);
CREATE TABLE BaseItem_Allergy(
  baseitem_id INT,
  allergy VARCHAR(30),
  PRIMARY KEY (baseitme_id, allergy),
  FOREIGN KEY (baseitem_id) REFERENCES BaseItem(id),
  CHECK (allergy in ('MILK', 'EGGS', 'FISH', 'SHELLFISH', 'TREE_NUTS', 'PEANUTS', 'WHEAT', 'SOYBEANS'))
);
CREATE TABLE BaseItem_Dietary(
  baseitem_id INT,
  dietary VARCHAR(30),
  PRIMARY KEY (baseitem_id, dietary),
  FOREIGN KEY (baseitem_id) REFERENCES BaseItem(id),
  CHECK (dietary IN ('HALAL', 'VEGAN', 'VEGETARIAN', 'GLUTENFREE'))
);
